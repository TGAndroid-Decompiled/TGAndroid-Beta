package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class vs9 extends CameraCaptureSession.CaptureCallback {
    public final at9 a;

    public vs9(at9 at9Var) {
        this.a = at9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        at9 at9Var = this.a;
        et9 et9Var = at9Var.j;
        if (cameraCaptureSession == at9Var.z) {
            if (at9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == at9Var.T) {
                    at9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!at9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (at9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        et9Var.b("torch result confirmed: enabled=" + at9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + at9Var.Q + ", retries=" + at9Var.R);
                        at9Var.P = false;
                    } else {
                        int i2 = at9Var.Q;
                        if (i2 == 3 && (i = at9Var.R) == 0) {
                            at9Var.R = i + 1;
                            at9Var.Q = 0;
                            et9Var.b("torch result not applied; rebuilding request: enabled=" + at9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            at9Var.a();
                        } else if (i2 >= 6) {
                            et9Var.b("torch result failed: enabled=" + at9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + at9Var.R);
                            at9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > at9Var.W0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (at9Var.V0 == 0) {
                    at9Var.V0 = l.longValue();
                    at9Var.X0 = 1L;
                } else {
                    long longValue = l.longValue() - at9Var.W0;
                    at9Var.Z0++;
                    at9Var.a1 += longValue;
                    double d = longValue;
                    at9Var.b1 = (d * d) + at9Var.b1;
                    long j = at9Var.c1;
                    if (j == 0 || longValue < j) {
                        at9Var.c1 = longValue;
                    }
                    at9Var.d1 = Math.max(at9Var.d1, longValue);
                    if (longValue > 50000000) {
                        at9Var.e1++;
                    }
                    if (longValue > 100000000) {
                        at9Var.f1++;
                    }
                    at9Var.X0++;
                }
                long j2 = at9Var.Y0;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    at9Var.g1++;
                    at9Var.h1 += j3;
                    at9Var.i1 = Math.max(at9Var.i1, j3);
                }
                at9Var.Y0 = elapsedRealtimeNanos;
                at9Var.W0 = l.longValue();
                long longValue2 = l.longValue() - at9Var.V0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (at9Var.X0 - 1)) * 1.0E9f) / ((float) longValue2);
                    ou9 ou9Var = at9Var.I;
                    if (ou9Var == null) {
                        b = 0;
                    } else {
                        b = ou9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) at9Var.h.a);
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
                    sb.append(at9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(at9.d(at9Var.a1, at9Var.Z0));
                    sb.append(", min=");
                    sb.append(((float) at9Var.c1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) at9Var.d1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(at9.U(at9Var.b1, at9Var.a1, at9Var.Z0));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(at9Var.e1);
                    sb.append(", over100ms=");
                    sb.append(at9Var.f1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(at9.d(at9Var.h1, at9Var.g1));
                    sb.append(", max=");
                    sb.append(((float) at9Var.i1) / 1000000.0f);
                    sb.append("}");
                    et9Var.b(sb.toString());
                    at9Var.N();
                    at9Var.V0 = l.longValue();
                    at9Var.W0 = l.longValue();
                    at9Var.X0 = 1L;
                    at9Var.Y0 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
