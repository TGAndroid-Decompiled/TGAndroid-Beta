package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class lu9 extends CameraCaptureSession.CaptureCallback {
    public final qu9 a;

    public lu9(qu9 qu9Var) {
        this.a = qu9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        qu9 qu9Var = this.a;
        uu9 uu9Var = qu9Var.j;
        if (cameraCaptureSession == qu9Var.z) {
            if (qu9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == qu9Var.T) {
                    qu9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!qu9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (qu9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        uu9Var.b("torch result confirmed: enabled=" + qu9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + qu9Var.Q + ", retries=" + qu9Var.R);
                        qu9Var.P = false;
                    } else {
                        int i2 = qu9Var.Q;
                        if (i2 == 3 && (i = qu9Var.R) == 0) {
                            qu9Var.R = i + 1;
                            qu9Var.Q = 0;
                            uu9Var.b("torch result not applied; rebuilding request: enabled=" + qu9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            qu9Var.a();
                        } else if (i2 >= 6) {
                            uu9Var.b("torch result failed: enabled=" + qu9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + qu9Var.R);
                            qu9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > qu9Var.Y0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (qu9Var.X0 == 0) {
                    qu9Var.X0 = l.longValue();
                    qu9Var.Z0 = 1L;
                } else {
                    long longValue = l.longValue() - qu9Var.Y0;
                    qu9Var.b1++;
                    qu9Var.c1 += longValue;
                    double d = longValue;
                    qu9Var.d1 = (d * d) + qu9Var.d1;
                    long j = qu9Var.e1;
                    if (j == 0 || longValue < j) {
                        qu9Var.e1 = longValue;
                    }
                    qu9Var.f1 = Math.max(qu9Var.f1, longValue);
                    if (longValue > 50000000) {
                        qu9Var.g1++;
                    }
                    if (longValue > 100000000) {
                        qu9Var.h1++;
                    }
                    qu9Var.Z0++;
                }
                long j2 = qu9Var.a1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    qu9Var.i1++;
                    qu9Var.j1 += j3;
                    qu9Var.k1 = Math.max(qu9Var.k1, j3);
                }
                qu9Var.a1 = elapsedRealtimeNanos;
                qu9Var.Y0 = l.longValue();
                long longValue2 = l.longValue() - qu9Var.X0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (qu9Var.Z0 - 1)) * 1.0E9f) / ((float) longValue2);
                    ew9 ew9Var = qu9Var.I;
                    if (ew9Var == null) {
                        b = 0;
                    } else {
                        b = ew9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) qu9Var.h.a);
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
                    sb.append(qu9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(qu9.d(qu9Var.c1, qu9Var.b1));
                    sb.append(", min=");
                    sb.append(((float) qu9Var.e1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) qu9Var.f1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(qu9.V(qu9Var.d1, qu9Var.c1, qu9Var.b1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(qu9Var.g1);
                    sb.append(", over100ms=");
                    sb.append(qu9Var.h1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(qu9.d(qu9Var.j1, qu9Var.i1));
                    sb.append(", max=");
                    sb.append(((float) qu9Var.k1) / 1000000.0f);
                    sb.append("}");
                    uu9Var.b(sb.toString());
                    qu9Var.O();
                    qu9Var.X0 = l.longValue();
                    qu9Var.Y0 = l.longValue();
                    qu9Var.Z0 = 1L;
                    qu9Var.a1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
