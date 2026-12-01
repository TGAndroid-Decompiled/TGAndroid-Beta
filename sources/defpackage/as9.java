package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class as9 extends CameraCaptureSession.CaptureCallback {
    public final fs9 a;

    public as9(fs9 fs9Var) {
        this.a = fs9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        fs9 fs9Var = this.a;
        js9 js9Var = fs9Var.j;
        if (cameraCaptureSession == fs9Var.z) {
            if (fs9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == fs9Var.T) {
                    fs9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!fs9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (fs9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        js9Var.b("torch result confirmed: enabled=" + fs9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + fs9Var.Q + ", retries=" + fs9Var.R);
                        fs9Var.P = false;
                    } else {
                        int i2 = fs9Var.Q;
                        if (i2 == 3 && (i = fs9Var.R) == 0) {
                            fs9Var.R = i + 1;
                            fs9Var.Q = 0;
                            js9Var.b("torch result not applied; rebuilding request: enabled=" + fs9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            fs9Var.a();
                        } else if (i2 >= 6) {
                            js9Var.b("torch result failed: enabled=" + fs9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + fs9Var.R);
                            fs9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > fs9Var.W0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (fs9Var.V0 == 0) {
                    fs9Var.V0 = l.longValue();
                    fs9Var.X0 = 1L;
                } else {
                    long longValue = l.longValue() - fs9Var.W0;
                    fs9Var.Z0++;
                    fs9Var.a1 += longValue;
                    double d = longValue;
                    fs9Var.b1 = (d * d) + fs9Var.b1;
                    long j = fs9Var.c1;
                    if (j == 0 || longValue < j) {
                        fs9Var.c1 = longValue;
                    }
                    fs9Var.d1 = Math.max(fs9Var.d1, longValue);
                    if (longValue > 50000000) {
                        fs9Var.e1++;
                    }
                    if (longValue > 100000000) {
                        fs9Var.f1++;
                    }
                    fs9Var.X0++;
                }
                long j2 = fs9Var.Y0;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    fs9Var.g1++;
                    fs9Var.h1 += j3;
                    fs9Var.i1 = Math.max(fs9Var.i1, j3);
                }
                fs9Var.Y0 = elapsedRealtimeNanos;
                fs9Var.W0 = l.longValue();
                long longValue2 = l.longValue() - fs9Var.V0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (fs9Var.X0 - 1)) * 1.0E9f) / ((float) longValue2);
                    ut9 ut9Var = fs9Var.I;
                    if (ut9Var == null) {
                        b = 0;
                    } else {
                        b = ut9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) fs9Var.h.a);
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
                    sb.append(fs9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(fs9.d(fs9Var.a1, fs9Var.Z0));
                    sb.append(", min=");
                    sb.append(((float) fs9Var.c1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) fs9Var.d1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(fs9.U(fs9Var.b1, fs9Var.a1, fs9Var.Z0));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(fs9Var.e1);
                    sb.append(", over100ms=");
                    sb.append(fs9Var.f1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(fs9.d(fs9Var.h1, fs9Var.g1));
                    sb.append(", max=");
                    sb.append(((float) fs9Var.i1) / 1000000.0f);
                    sb.append("}");
                    js9Var.b(sb.toString());
                    fs9Var.N();
                    fs9Var.V0 = l.longValue();
                    fs9Var.W0 = l.longValue();
                    fs9Var.X0 = 1L;
                    fs9Var.Y0 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
