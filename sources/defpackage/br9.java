package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class br9 extends CameraCaptureSession.CaptureCallback {
    public final gr9 a;

    public br9(gr9 gr9Var) {
        this.a = gr9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        gr9 gr9Var = this.a;
        kr9 kr9Var = gr9Var.j;
        if (cameraCaptureSession == gr9Var.z) {
            if (gr9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == gr9Var.T) {
                    gr9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!gr9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (gr9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        kr9Var.b("torch result confirmed: enabled=" + gr9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + gr9Var.Q + ", retries=" + gr9Var.R);
                        gr9Var.P = false;
                    } else {
                        int i2 = gr9Var.Q;
                        if (i2 == 3 && (i = gr9Var.R) == 0) {
                            gr9Var.R = i + 1;
                            gr9Var.Q = 0;
                            kr9Var.b("torch result not applied; rebuilding request: enabled=" + gr9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            gr9Var.a();
                        } else if (i2 >= 6) {
                            kr9Var.b("torch result failed: enabled=" + gr9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + gr9Var.R);
                            gr9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > gr9Var.W0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (gr9Var.V0 == 0) {
                    gr9Var.V0 = l.longValue();
                    gr9Var.X0 = 1L;
                } else {
                    long longValue = l.longValue() - gr9Var.W0;
                    gr9Var.Z0++;
                    gr9Var.a1 += longValue;
                    double d = longValue;
                    gr9Var.b1 = (d * d) + gr9Var.b1;
                    long j = gr9Var.c1;
                    if (j == 0 || longValue < j) {
                        gr9Var.c1 = longValue;
                    }
                    gr9Var.d1 = Math.max(gr9Var.d1, longValue);
                    if (longValue > 50000000) {
                        gr9Var.e1++;
                    }
                    if (longValue > 100000000) {
                        gr9Var.f1++;
                    }
                    gr9Var.X0++;
                }
                long j2 = gr9Var.Y0;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    gr9Var.g1++;
                    gr9Var.h1 += j3;
                    gr9Var.i1 = Math.max(gr9Var.i1, j3);
                }
                gr9Var.Y0 = elapsedRealtimeNanos;
                gr9Var.W0 = l.longValue();
                long longValue2 = l.longValue() - gr9Var.V0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (gr9Var.X0 - 1)) * 1.0E9f) / ((float) longValue2);
                    vs9 vs9Var = gr9Var.I;
                    if (vs9Var == null) {
                        b = 0;
                    } else {
                        b = vs9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) gr9Var.h.a);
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
                    sb.append(gr9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(gr9.d(gr9Var.a1, gr9Var.Z0));
                    sb.append(", min=");
                    sb.append(((float) gr9Var.c1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) gr9Var.d1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(gr9.U(gr9Var.b1, gr9Var.a1, gr9Var.Z0));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(gr9Var.e1);
                    sb.append(", over100ms=");
                    sb.append(gr9Var.f1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(gr9.d(gr9Var.h1, gr9Var.g1));
                    sb.append(", max=");
                    sb.append(((float) gr9Var.i1) / 1000000.0f);
                    sb.append("}");
                    kr9Var.b(sb.toString());
                    gr9Var.N();
                    gr9Var.V0 = l.longValue();
                    gr9Var.W0 = l.longValue();
                    gr9Var.X0 = 1L;
                    gr9Var.Y0 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
