package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class dq9 extends CameraCaptureSession.CaptureCallback {
    public final iq9 a;

    public dq9(iq9 iq9Var) {
        this.a = iq9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        iq9 iq9Var = this.a;
        mq9 mq9Var = iq9Var.j;
        if (cameraCaptureSession == iq9Var.z) {
            if (iq9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == iq9Var.T) {
                    iq9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!iq9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (iq9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        mq9Var.b("torch result confirmed: enabled=" + iq9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + iq9Var.Q + ", retries=" + iq9Var.R);
                        iq9Var.P = false;
                    } else {
                        int i2 = iq9Var.Q;
                        if (i2 == 3 && (i = iq9Var.R) == 0) {
                            iq9Var.R = i + 1;
                            iq9Var.Q = 0;
                            mq9Var.b("torch result not applied; rebuilding request: enabled=" + iq9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            iq9Var.a();
                        } else if (i2 >= 6) {
                            mq9Var.b("torch result failed: enabled=" + iq9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + iq9Var.R);
                            iq9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > iq9Var.W0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (iq9Var.V0 == 0) {
                    iq9Var.V0 = l.longValue();
                    iq9Var.X0 = 1L;
                } else {
                    long longValue = l.longValue() - iq9Var.W0;
                    iq9Var.Z0++;
                    iq9Var.a1 += longValue;
                    double d = longValue;
                    iq9Var.b1 = (d * d) + iq9Var.b1;
                    long j = iq9Var.c1;
                    if (j == 0 || longValue < j) {
                        iq9Var.c1 = longValue;
                    }
                    iq9Var.d1 = Math.max(iq9Var.d1, longValue);
                    if (longValue > 50000000) {
                        iq9Var.e1++;
                    }
                    if (longValue > 100000000) {
                        iq9Var.f1++;
                    }
                    iq9Var.X0++;
                }
                long j2 = iq9Var.Y0;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    iq9Var.g1++;
                    iq9Var.h1 += j3;
                    iq9Var.i1 = Math.max(iq9Var.i1, j3);
                }
                iq9Var.Y0 = elapsedRealtimeNanos;
                iq9Var.W0 = l.longValue();
                long longValue2 = l.longValue() - iq9Var.V0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (iq9Var.X0 - 1)) * 1.0E9f) / ((float) longValue2);
                    wr9 wr9Var = iq9Var.I;
                    if (wr9Var == null) {
                        b = 0;
                    } else {
                        b = wr9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) iq9Var.h.a);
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
                    sb.append(iq9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(iq9.d(iq9Var.a1, iq9Var.Z0));
                    sb.append(", min=");
                    sb.append(((float) iq9Var.c1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) iq9Var.d1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(iq9.U(iq9Var.b1, iq9Var.a1, iq9Var.Z0));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(iq9Var.e1);
                    sb.append(", over100ms=");
                    sb.append(iq9Var.f1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(iq9.d(iq9Var.h1, iq9Var.g1));
                    sb.append(", max=");
                    sb.append(((float) iq9Var.i1) / 1000000.0f);
                    sb.append("}");
                    mq9Var.b(sb.toString());
                    iq9Var.N();
                    iq9Var.V0 = l.longValue();
                    iq9Var.W0 = l.longValue();
                    iq9Var.X0 = 1L;
                    iq9Var.Y0 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
