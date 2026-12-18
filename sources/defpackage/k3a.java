package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class k3a extends CameraCaptureSession.CaptureCallback {
    public final o3a a;

    public k3a(o3a o3aVar) {
        this.a = o3aVar;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        o3a o3aVar = this.a;
        r3a r3aVar = o3aVar.j;
        if (cameraCaptureSession == o3aVar.z) {
            if (o3aVar.Q) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == o3aVar.U) {
                    o3aVar.R++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!o3aVar.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (o3aVar.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        r3aVar.b("torch result confirmed: enabled=" + o3aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + o3aVar.R + ", retries=" + o3aVar.S);
                        o3aVar.Q = false;
                    } else {
                        int i2 = o3aVar.R;
                        if (i2 == 3 && (i = o3aVar.S) == 0) {
                            o3aVar.S = i + 1;
                            o3aVar.R = 0;
                            r3aVar.b("torch result not applied; rebuilding request: enabled=" + o3aVar.O + ", resultMode=" + num + ", flashState=" + num2);
                            o3aVar.a();
                        } else if (i2 >= 6) {
                            r3aVar.b("torch result failed: enabled=" + o3aVar.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + o3aVar.S);
                            o3aVar.Q = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > o3aVar.Z0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (o3aVar.Y0 == 0) {
                    o3aVar.Y0 = l.longValue();
                    o3aVar.a1 = 1L;
                } else {
                    long longValue = l.longValue() - o3aVar.Z0;
                    o3aVar.c1++;
                    o3aVar.d1 += longValue;
                    double d = longValue;
                    o3aVar.e1 = (d * d) + o3aVar.e1;
                    long j = o3aVar.f1;
                    if (j == 0 || longValue < j) {
                        o3aVar.f1 = longValue;
                    }
                    o3aVar.g1 = Math.max(o3aVar.g1, longValue);
                    if (longValue > 50000000) {
                        o3aVar.h1++;
                    }
                    if (longValue > 100000000) {
                        o3aVar.i1++;
                    }
                    o3aVar.a1++;
                }
                long j2 = o3aVar.b1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    o3aVar.j1++;
                    o3aVar.k1 += j3;
                    o3aVar.l1 = Math.max(o3aVar.l1, j3);
                }
                o3aVar.b1 = elapsedRealtimeNanos;
                o3aVar.Z0 = l.longValue();
                long longValue2 = l.longValue() - o3aVar.Y0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (o3aVar.a1 - 1)) * 1.0E9f) / ((float) longValue2);
                    m5a m5aVar = o3aVar.I;
                    if (m5aVar == null) {
                        b = 0;
                    } else {
                        b = m5aVar.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) o3aVar.h.a);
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
                    sb.append(o3aVar.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(o3a.d(o3aVar.d1, o3aVar.c1));
                    sb.append(", min=");
                    sb.append(((float) o3aVar.f1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) o3aVar.g1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(o3a.W(o3aVar.e1, o3aVar.d1, o3aVar.c1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(o3aVar.h1);
                    sb.append(", over100ms=");
                    sb.append(o3aVar.i1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(o3a.d(o3aVar.k1, o3aVar.j1));
                    sb.append(", max=");
                    sb.append(((float) o3aVar.l1) / 1000000.0f);
                    sb.append("}");
                    r3aVar.b(sb.toString());
                    o3aVar.Q();
                    o3aVar.Y0 = l.longValue();
                    o3aVar.Z0 = l.longValue();
                    o3aVar.a1 = 1L;
                    o3aVar.b1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
