package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class up9 extends CameraCaptureSession.CaptureCallback {
    public final yp9 a;

    public up9(yp9 yp9Var) {
        this.a = yp9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        yp9 yp9Var = this.a;
        cq9 cq9Var = yp9Var.j;
        if (cameraCaptureSession == yp9Var.z) {
            if (yp9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == yp9Var.T) {
                    yp9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!yp9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (yp9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        cq9Var.b("torch result confirmed: enabled=" + yp9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + yp9Var.Q + ", retries=" + yp9Var.R);
                        yp9Var.P = false;
                    } else {
                        int i2 = yp9Var.Q;
                        if (i2 == 3 && (i = yp9Var.R) == 0) {
                            yp9Var.R = i + 1;
                            yp9Var.Q = 0;
                            cq9Var.b("torch result not applied; rebuilding request: enabled=" + yp9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            yp9Var.a();
                        } else if (i2 >= 6) {
                            cq9Var.b("torch result failed: enabled=" + yp9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + yp9Var.R);
                            yp9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > yp9Var.W0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (yp9Var.V0 == 0) {
                    yp9Var.V0 = l.longValue();
                    yp9Var.X0 = 1L;
                } else {
                    long longValue = l.longValue() - yp9Var.W0;
                    yp9Var.Z0++;
                    yp9Var.a1 += longValue;
                    double d = longValue;
                    yp9Var.b1 = (d * d) + yp9Var.b1;
                    long j = yp9Var.c1;
                    if (j == 0 || longValue < j) {
                        yp9Var.c1 = longValue;
                    }
                    yp9Var.d1 = Math.max(yp9Var.d1, longValue);
                    if (longValue > 50000000) {
                        yp9Var.e1++;
                    }
                    if (longValue > 100000000) {
                        yp9Var.f1++;
                    }
                    yp9Var.X0++;
                }
                long j2 = yp9Var.Y0;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    yp9Var.g1++;
                    yp9Var.h1 += j3;
                    yp9Var.i1 = Math.max(yp9Var.i1, j3);
                }
                yp9Var.Y0 = elapsedRealtimeNanos;
                yp9Var.W0 = l.longValue();
                long longValue2 = l.longValue() - yp9Var.V0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (yp9Var.X0 - 1)) * 1.0E9f) / ((float) longValue2);
                    or9 or9Var = yp9Var.I;
                    if (or9Var == null) {
                        b = 0;
                    } else {
                        b = or9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) yp9Var.h.a);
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
                    sb.append(yp9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(yp9.d(yp9Var.a1, yp9Var.Z0));
                    sb.append(", min=");
                    sb.append(((float) yp9Var.c1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) yp9Var.d1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(yp9.U(yp9Var.b1, yp9Var.a1, yp9Var.Z0));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(yp9Var.e1);
                    sb.append(", over100ms=");
                    sb.append(yp9Var.f1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(yp9.d(yp9Var.h1, yp9Var.g1));
                    sb.append(", max=");
                    sb.append(((float) yp9Var.i1) / 1000000.0f);
                    sb.append("}");
                    cq9Var.b(sb.toString());
                    yp9Var.N();
                    yp9Var.V0 = l.longValue();
                    yp9Var.W0 = l.longValue();
                    yp9Var.X0 = 1L;
                    yp9Var.Y0 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
