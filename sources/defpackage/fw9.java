package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class fw9 extends CameraCaptureSession.CaptureCallback {
    public final jw9 a;

    public fw9(jw9 jw9Var) {
        this.a = jw9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        jw9 jw9Var = this.a;
        nw9 nw9Var = jw9Var.j;
        if (cameraCaptureSession == jw9Var.z) {
            if (jw9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == jw9Var.T) {
                    jw9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!jw9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (jw9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        nw9Var.b("torch result confirmed: enabled=" + jw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + jw9Var.Q + ", retries=" + jw9Var.R);
                        jw9Var.P = false;
                    } else {
                        int i2 = jw9Var.Q;
                        if (i2 == 3 && (i = jw9Var.R) == 0) {
                            jw9Var.R = i + 1;
                            jw9Var.Q = 0;
                            nw9Var.b("torch result not applied; rebuilding request: enabled=" + jw9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            jw9Var.a();
                        } else if (i2 >= 6) {
                            nw9Var.b("torch result failed: enabled=" + jw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + jw9Var.R);
                            jw9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > jw9Var.Y0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (jw9Var.X0 == 0) {
                    jw9Var.X0 = l.longValue();
                    jw9Var.Z0 = 1L;
                } else {
                    long longValue = l.longValue() - jw9Var.Y0;
                    jw9Var.b1++;
                    jw9Var.c1 += longValue;
                    double d = longValue;
                    jw9Var.d1 = (d * d) + jw9Var.d1;
                    long j = jw9Var.e1;
                    if (j == 0 || longValue < j) {
                        jw9Var.e1 = longValue;
                    }
                    jw9Var.f1 = Math.max(jw9Var.f1, longValue);
                    if (longValue > 50000000) {
                        jw9Var.g1++;
                    }
                    if (longValue > 100000000) {
                        jw9Var.h1++;
                    }
                    jw9Var.Z0++;
                }
                long j2 = jw9Var.a1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    jw9Var.i1++;
                    jw9Var.j1 += j3;
                    jw9Var.k1 = Math.max(jw9Var.k1, j3);
                }
                jw9Var.a1 = elapsedRealtimeNanos;
                jw9Var.Y0 = l.longValue();
                long longValue2 = l.longValue() - jw9Var.X0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (jw9Var.Z0 - 1)) * 1.0E9f) / ((float) longValue2);
                    xx9 xx9Var = jw9Var.I;
                    if (xx9Var == null) {
                        b = 0;
                    } else {
                        b = xx9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) jw9Var.h.a);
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
                    sb.append(jw9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(jw9.d(jw9Var.c1, jw9Var.b1));
                    sb.append(", min=");
                    sb.append(((float) jw9Var.e1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) jw9Var.f1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(jw9.V(jw9Var.d1, jw9Var.c1, jw9Var.b1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(jw9Var.g1);
                    sb.append(", over100ms=");
                    sb.append(jw9Var.h1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(jw9.d(jw9Var.j1, jw9Var.i1));
                    sb.append(", max=");
                    sb.append(((float) jw9Var.k1) / 1000000.0f);
                    sb.append("}");
                    nw9Var.b(sb.toString());
                    jw9Var.O();
                    jw9Var.X0 = l.longValue();
                    jw9Var.Y0 = l.longValue();
                    jw9Var.Z0 = 1L;
                    jw9Var.a1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
