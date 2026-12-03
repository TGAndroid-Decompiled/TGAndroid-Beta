package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class us9 extends CameraCaptureSession.CaptureCallback {
    public final zs9 a;

    public us9(zs9 zs9Var) {
        this.a = zs9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        zs9 zs9Var = this.a;
        dt9 dt9Var = zs9Var.j;
        if (cameraCaptureSession == zs9Var.z) {
            if (zs9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == zs9Var.T) {
                    zs9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!zs9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (zs9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        dt9Var.b("torch result confirmed: enabled=" + zs9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + zs9Var.Q + ", retries=" + zs9Var.R);
                        zs9Var.P = false;
                    } else {
                        int i2 = zs9Var.Q;
                        if (i2 == 3 && (i = zs9Var.R) == 0) {
                            zs9Var.R = i + 1;
                            zs9Var.Q = 0;
                            dt9Var.b("torch result not applied; rebuilding request: enabled=" + zs9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            zs9Var.a();
                        } else if (i2 >= 6) {
                            dt9Var.b("torch result failed: enabled=" + zs9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + zs9Var.R);
                            zs9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > zs9Var.W0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (zs9Var.V0 == 0) {
                    zs9Var.V0 = l.longValue();
                    zs9Var.X0 = 1L;
                } else {
                    long longValue = l.longValue() - zs9Var.W0;
                    zs9Var.Z0++;
                    zs9Var.a1 += longValue;
                    double d = longValue;
                    zs9Var.b1 = (d * d) + zs9Var.b1;
                    long j = zs9Var.c1;
                    if (j == 0 || longValue < j) {
                        zs9Var.c1 = longValue;
                    }
                    zs9Var.d1 = Math.max(zs9Var.d1, longValue);
                    if (longValue > 50000000) {
                        zs9Var.e1++;
                    }
                    if (longValue > 100000000) {
                        zs9Var.f1++;
                    }
                    zs9Var.X0++;
                }
                long j2 = zs9Var.Y0;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    zs9Var.g1++;
                    zs9Var.h1 += j3;
                    zs9Var.i1 = Math.max(zs9Var.i1, j3);
                }
                zs9Var.Y0 = elapsedRealtimeNanos;
                zs9Var.W0 = l.longValue();
                long longValue2 = l.longValue() - zs9Var.V0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (zs9Var.X0 - 1)) * 1.0E9f) / ((float) longValue2);
                    nu9 nu9Var = zs9Var.I;
                    if (nu9Var == null) {
                        b = 0;
                    } else {
                        b = nu9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) zs9Var.h.a);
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
                    sb.append(zs9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(zs9.d(zs9Var.a1, zs9Var.Z0));
                    sb.append(", min=");
                    sb.append(((float) zs9Var.c1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) zs9Var.d1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(zs9.U(zs9Var.b1, zs9Var.a1, zs9Var.Z0));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(zs9Var.e1);
                    sb.append(", over100ms=");
                    sb.append(zs9Var.f1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(zs9.d(zs9Var.h1, zs9Var.g1));
                    sb.append(", max=");
                    sb.append(((float) zs9Var.i1) / 1000000.0f);
                    sb.append("}");
                    dt9Var.b(sb.toString());
                    zs9Var.N();
                    zs9Var.V0 = l.longValue();
                    zs9Var.W0 = l.longValue();
                    zs9Var.X0 = 1L;
                    zs9Var.Y0 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
