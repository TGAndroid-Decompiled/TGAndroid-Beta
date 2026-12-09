package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class hv9 extends CameraCaptureSession.CaptureCallback {
    public final mv9 a;

    public hv9(mv9 mv9Var) {
        this.a = mv9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        mv9 mv9Var = this.a;
        qv9 qv9Var = mv9Var.j;
        if (cameraCaptureSession == mv9Var.z) {
            if (mv9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == mv9Var.T) {
                    mv9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!mv9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (mv9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        qv9Var.b("torch result confirmed: enabled=" + mv9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + mv9Var.Q + ", retries=" + mv9Var.R);
                        mv9Var.P = false;
                    } else {
                        int i2 = mv9Var.Q;
                        if (i2 == 3 && (i = mv9Var.R) == 0) {
                            mv9Var.R = i + 1;
                            mv9Var.Q = 0;
                            qv9Var.b("torch result not applied; rebuilding request: enabled=" + mv9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            mv9Var.a();
                        } else if (i2 >= 6) {
                            qv9Var.b("torch result failed: enabled=" + mv9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + mv9Var.R);
                            mv9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > mv9Var.Y0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (mv9Var.X0 == 0) {
                    mv9Var.X0 = l.longValue();
                    mv9Var.Z0 = 1L;
                } else {
                    long longValue = l.longValue() - mv9Var.Y0;
                    mv9Var.b1++;
                    mv9Var.c1 += longValue;
                    double d = longValue;
                    mv9Var.d1 = (d * d) + mv9Var.d1;
                    long j = mv9Var.e1;
                    if (j == 0 || longValue < j) {
                        mv9Var.e1 = longValue;
                    }
                    mv9Var.f1 = Math.max(mv9Var.f1, longValue);
                    if (longValue > 50000000) {
                        mv9Var.g1++;
                    }
                    if (longValue > 100000000) {
                        mv9Var.h1++;
                    }
                    mv9Var.Z0++;
                }
                long j2 = mv9Var.a1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    mv9Var.i1++;
                    mv9Var.j1 += j3;
                    mv9Var.k1 = Math.max(mv9Var.k1, j3);
                }
                mv9Var.a1 = elapsedRealtimeNanos;
                mv9Var.Y0 = l.longValue();
                long longValue2 = l.longValue() - mv9Var.X0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (mv9Var.Z0 - 1)) * 1.0E9f) / ((float) longValue2);
                    ax9 ax9Var = mv9Var.I;
                    if (ax9Var == null) {
                        b = 0;
                    } else {
                        b = ax9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) mv9Var.h.a);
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
                    sb.append(mv9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(mv9.d(mv9Var.c1, mv9Var.b1));
                    sb.append(", min=");
                    sb.append(((float) mv9Var.e1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) mv9Var.f1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(mv9.V(mv9Var.d1, mv9Var.c1, mv9Var.b1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(mv9Var.g1);
                    sb.append(", over100ms=");
                    sb.append(mv9Var.h1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(mv9.d(mv9Var.j1, mv9Var.i1));
                    sb.append(", max=");
                    sb.append(((float) mv9Var.k1) / 1000000.0f);
                    sb.append("}");
                    qv9Var.b(sb.toString());
                    mv9Var.O();
                    mv9Var.X0 = l.longValue();
                    mv9Var.Y0 = l.longValue();
                    mv9Var.Z0 = 1L;
                    mv9Var.a1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
