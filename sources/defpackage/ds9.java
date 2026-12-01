package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class ds9 extends CameraCaptureSession.CaptureCallback {
    public final is9 a;

    public ds9(is9 is9Var) {
        this.a = is9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        is9 is9Var = this.a;
        ms9 ms9Var = is9Var.j;
        if (cameraCaptureSession == is9Var.z) {
            if (is9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == is9Var.T) {
                    is9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!is9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (is9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        ms9Var.b("torch result confirmed: enabled=" + is9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + is9Var.Q + ", retries=" + is9Var.R);
                        is9Var.P = false;
                    } else {
                        int i2 = is9Var.Q;
                        if (i2 == 3 && (i = is9Var.R) == 0) {
                            is9Var.R = i + 1;
                            is9Var.Q = 0;
                            ms9Var.b("torch result not applied; rebuilding request: enabled=" + is9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            is9Var.a();
                        } else if (i2 >= 6) {
                            ms9Var.b("torch result failed: enabled=" + is9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + is9Var.R);
                            is9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > is9Var.W0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (is9Var.V0 == 0) {
                    is9Var.V0 = l.longValue();
                    is9Var.X0 = 1L;
                } else {
                    long longValue = l.longValue() - is9Var.W0;
                    is9Var.Z0++;
                    is9Var.a1 += longValue;
                    double d = longValue;
                    is9Var.b1 = (d * d) + is9Var.b1;
                    long j = is9Var.c1;
                    if (j == 0 || longValue < j) {
                        is9Var.c1 = longValue;
                    }
                    is9Var.d1 = Math.max(is9Var.d1, longValue);
                    if (longValue > 50000000) {
                        is9Var.e1++;
                    }
                    if (longValue > 100000000) {
                        is9Var.f1++;
                    }
                    is9Var.X0++;
                }
                long j2 = is9Var.Y0;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    is9Var.g1++;
                    is9Var.h1 += j3;
                    is9Var.i1 = Math.max(is9Var.i1, j3);
                }
                is9Var.Y0 = elapsedRealtimeNanos;
                is9Var.W0 = l.longValue();
                long longValue2 = l.longValue() - is9Var.V0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (is9Var.X0 - 1)) * 1.0E9f) / ((float) longValue2);
                    xt9 xt9Var = is9Var.I;
                    if (xt9Var == null) {
                        b = 0;
                    } else {
                        b = xt9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) is9Var.h.a);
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
                    sb.append(is9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(is9.d(is9Var.a1, is9Var.Z0));
                    sb.append(", min=");
                    sb.append(((float) is9Var.c1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) is9Var.d1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(is9.U(is9Var.b1, is9Var.a1, is9Var.Z0));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(is9Var.e1);
                    sb.append(", over100ms=");
                    sb.append(is9Var.f1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(is9.d(is9Var.h1, is9Var.g1));
                    sb.append(", max=");
                    sb.append(((float) is9Var.i1) / 1000000.0f);
                    sb.append("}");
                    ms9Var.b(sb.toString());
                    is9Var.N();
                    is9Var.V0 = l.longValue();
                    is9Var.W0 = l.longValue();
                    is9Var.X0 = 1L;
                    is9Var.Y0 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
