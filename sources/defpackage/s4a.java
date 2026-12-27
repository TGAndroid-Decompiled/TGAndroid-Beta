package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class s4a extends CameraCaptureSession.CaptureCallback {
    public final w4a a;

    public s4a(w4a w4aVar) {
        this.a = w4aVar;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        w4a w4aVar = this.a;
        z4a z4aVar = w4aVar.j;
        if (cameraCaptureSession == w4aVar.z) {
            if (w4aVar.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == w4aVar.U) {
                    w4aVar.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!w4aVar.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (w4aVar.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        z4aVar.b("torch result confirmed: enabled=" + w4aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + w4aVar.R + ", retries=" + w4aVar.S);
                        w4aVar.Q = false;
                    } else {
                        int i2 = w4aVar.R;
                        if (i2 == 3 && (i = w4aVar.S) == 0) {
                            w4aVar.S = i + 1;
                            w4aVar.R = 0;
                            z4aVar.b("torch result not applied; rebuilding request: enabled=" + w4aVar.O + ", resultMode=" + num + ", flashState=" + num2);
                            w4aVar.a();
                        } else if (i2 >= 6) {
                            z4aVar.b("torch result failed: enabled=" + w4aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + w4aVar.S);
                            w4aVar.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > w4aVar.a1) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (w4aVar.Z0 == 0) {
                    w4aVar.Z0 = l.longValue();
                    w4aVar.b1 = 1L;
                } else {
                    long longValue = l.longValue() - w4aVar.a1;
                    w4aVar.d1++;
                    w4aVar.e1 += longValue;
                    double d = longValue;
                    w4aVar.f1 = (d * d) + w4aVar.f1;
                    long j = w4aVar.g1;
                    if (j == 0 || longValue < j) {
                        w4aVar.g1 = longValue;
                    }
                    w4aVar.h1 = Math.max(w4aVar.h1, longValue);
                    if (longValue > 50000000) {
                        w4aVar.i1++;
                    }
                    if (longValue > 100000000) {
                        w4aVar.j1++;
                    }
                    w4aVar.b1++;
                }
                long j2 = w4aVar.c1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    w4aVar.k1++;
                    w4aVar.l1 += j3;
                    w4aVar.m1 = Math.max(w4aVar.m1, j3);
                }
                w4aVar.c1 = elapsedRealtimeNanos;
                w4aVar.a1 = l.longValue();
                long longValue2 = l.longValue() - w4aVar.Z0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (w4aVar.b1 - 1)) * 1.0E9f) / ((float) longValue2);
                    t6a t6aVar = w4aVar.I;
                    if (t6aVar == null) {
                        b = 0;
                    } else {
                        b = t6aVar.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) w4aVar.h.a);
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
                    sb.append(w4aVar.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(w4a.d(w4aVar.e1, w4aVar.d1));
                    sb.append(", min=");
                    sb.append(((float) w4aVar.g1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) w4aVar.h1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(w4a.Y(w4aVar.f1, w4aVar.e1, w4aVar.d1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(w4aVar.i1);
                    sb.append(", over100ms=");
                    sb.append(w4aVar.j1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(w4a.d(w4aVar.l1, w4aVar.k1));
                    sb.append(", max=");
                    sb.append(((float) w4aVar.m1) / 1000000.0f);
                    sb.append("}");
                    z4aVar.b(sb.toString());
                    w4aVar.S();
                    w4aVar.Z0 = l.longValue();
                    w4aVar.a1 = l.longValue();
                    w4aVar.b1 = 1L;
                    w4aVar.c1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
