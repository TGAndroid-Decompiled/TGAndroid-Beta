package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class ex9 extends CameraCaptureSession.CaptureCallback {
    public final ix9 a;

    public ex9(ix9 ix9Var) {
        this.a = ix9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        ix9 ix9Var = this.a;
        lx9 lx9Var = ix9Var.j;
        if (cameraCaptureSession == ix9Var.z) {
            if (ix9Var.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == ix9Var.U) {
                    ix9Var.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!ix9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (ix9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        lx9Var.b("torch result confirmed: enabled=" + ix9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + ix9Var.R + ", retries=" + ix9Var.S);
                        ix9Var.Q = false;
                    } else {
                        int i2 = ix9Var.R;
                        if (i2 == 3 && (i = ix9Var.S) == 0) {
                            ix9Var.S = i + 1;
                            ix9Var.R = 0;
                            lx9Var.b("torch result not applied; rebuilding request: enabled=" + ix9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            ix9Var.a();
                        } else if (i2 >= 6) {
                            lx9Var.b("torch result failed: enabled=" + ix9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + ix9Var.S);
                            ix9Var.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > ix9Var.a1) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (ix9Var.Z0 == 0) {
                    ix9Var.Z0 = l.longValue();
                    ix9Var.b1 = 1L;
                } else {
                    long longValue = l.longValue() - ix9Var.a1;
                    ix9Var.d1++;
                    ix9Var.e1 += longValue;
                    double d = longValue;
                    ix9Var.f1 = (d * d) + ix9Var.f1;
                    long j = ix9Var.g1;
                    if (j == 0 || longValue < j) {
                        ix9Var.g1 = longValue;
                    }
                    ix9Var.h1 = Math.max(ix9Var.h1, longValue);
                    if (longValue > 50000000) {
                        ix9Var.i1++;
                    }
                    if (longValue > 100000000) {
                        ix9Var.j1++;
                    }
                    ix9Var.b1++;
                }
                long j2 = ix9Var.c1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    ix9Var.k1++;
                    ix9Var.l1 += j3;
                    ix9Var.m1 = Math.max(ix9Var.m1, j3);
                }
                ix9Var.c1 = elapsedRealtimeNanos;
                ix9Var.a1 = l.longValue();
                long longValue2 = l.longValue() - ix9Var.Z0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (ix9Var.b1 - 1)) * 1.0E9f) / ((float) longValue2);
                    ez9 ez9Var = ix9Var.I;
                    if (ez9Var == null) {
                        b = 0;
                    } else {
                        b = ez9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) ix9Var.h.a);
                    sb.append(", activeFps=");
                    if (b == 0) {
                        valueOf = "unknown";
                    } else {
                        valueOf = Integer.valueOf(b);
                    }
                    sb.append(valueOf);
                    sb.append(", targetMet=");
                    if (b != 0 && f < b * 0.85f) {
                        z = false;
                    } else {
                        z = true;
                    }
                    sb.append(z);
                    sb.append(", fpsRange=");
                    sb.append(ix9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(ix9.d(ix9Var.e1, ix9Var.d1));
                    sb.append(", min=");
                    sb.append(((float) ix9Var.g1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) ix9Var.h1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(ix9.Y(ix9Var.f1, ix9Var.e1, ix9Var.d1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(ix9Var.i1);
                    sb.append(", over100ms=");
                    sb.append(ix9Var.j1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(ix9.d(ix9Var.l1, ix9Var.k1));
                    sb.append(", max=");
                    sb.append(((float) ix9Var.m1) / 1000000.0f);
                    sb.append("}");
                    lx9Var.b(sb.toString());
                    ix9Var.S();
                    ix9Var.Z0 = l.longValue();
                    ix9Var.a1 = l.longValue();
                    ix9Var.b1 = 1L;
                    ix9Var.c1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
