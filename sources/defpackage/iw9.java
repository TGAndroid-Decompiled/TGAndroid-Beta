package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.SystemClock;
public final class iw9 extends CameraCaptureSession.CaptureCallback {
    public final mw9 a;

    public iw9(mw9 mw9Var) {
        this.a = mw9Var;
    }

    @Override
    public final void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        byte b;
        Object valueOf;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        mw9 mw9Var = this.a;
        qw9 qw9Var = mw9Var.j;
        if (cameraCaptureSession == mw9Var.z) {
            if (mw9Var.P) {
                Object tag = captureRequest.getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == mw9Var.T) {
                    mw9Var.Q++;
                    Integer num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_MODE);
                    Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STATE);
                    if (!mw9Var.O ? !(num == null || num.intValue() == 0) : !(num != null && num.intValue() == 2)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (mw9Var.O && num2 != null && num2.intValue() != 3 && num2.intValue() != 4) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z2 && z3) {
                        qw9Var.b("torch result confirmed: enabled=" + mw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", frames=" + mw9Var.Q + ", retries=" + mw9Var.R);
                        mw9Var.P = false;
                    } else {
                        int i2 = mw9Var.Q;
                        if (i2 == 3 && (i = mw9Var.R) == 0) {
                            mw9Var.R = i + 1;
                            mw9Var.Q = 0;
                            qw9Var.b("torch result not applied; rebuilding request: enabled=" + mw9Var.O + ", resultMode=" + num + ", flashState=" + num2);
                            mw9Var.a();
                        } else if (i2 >= 6) {
                            qw9Var.b("torch result failed: enabled=" + mw9Var.O + ", resultMode=" + num + ", flashState=" + num2 + ", retries=" + mw9Var.R);
                            mw9Var.P = false;
                        }
                    }
                }
            }
            Long l = (Long) totalCaptureResult.get(CaptureResult.SENSOR_TIMESTAMP);
            if (l != null && l.longValue() > mw9Var.Y0) {
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                if (mw9Var.X0 == 0) {
                    mw9Var.X0 = l.longValue();
                    mw9Var.Z0 = 1L;
                } else {
                    long longValue = l.longValue() - mw9Var.Y0;
                    mw9Var.b1++;
                    mw9Var.c1 += longValue;
                    double d = longValue;
                    mw9Var.d1 = (d * d) + mw9Var.d1;
                    long j = mw9Var.e1;
                    if (j == 0 || longValue < j) {
                        mw9Var.e1 = longValue;
                    }
                    mw9Var.f1 = Math.max(mw9Var.f1, longValue);
                    if (longValue > 50000000) {
                        mw9Var.g1++;
                    }
                    if (longValue > 100000000) {
                        mw9Var.h1++;
                    }
                    mw9Var.Z0++;
                }
                long j2 = mw9Var.a1;
                if (j2 != 0) {
                    long j3 = elapsedRealtimeNanos - j2;
                    mw9Var.i1++;
                    mw9Var.j1 += j3;
                    mw9Var.k1 = Math.max(mw9Var.k1, j3);
                }
                mw9Var.a1 = elapsedRealtimeNanos;
                mw9Var.Y0 = l.longValue();
                long longValue2 = l.longValue() - mw9Var.X0;
                if (longValue2 >= 3000000000L) {
                    float f = (((float) (mw9Var.Z0 - 1)) * 1.0E9f) / ((float) longValue2);
                    ay9 ay9Var = mw9Var.I;
                    if (ay9Var == null) {
                        b = 0;
                    } else {
                        b = ay9Var.a;
                    }
                    StringBuilder sb = new StringBuilder("camera capture rate: measuredFps=");
                    sb.append(f);
                    sb.append(", requestedFps=");
                    sb.append((int) mw9Var.h.a);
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
                    sb.append(mw9Var.J);
                    sb.append(", sensorIntervalMs={avg=");
                    sb.append(mw9.d(mw9Var.c1, mw9Var.b1));
                    sb.append(", min=");
                    sb.append(((float) mw9Var.e1) / 1000000.0f);
                    sb.append(", max=");
                    sb.append(((float) mw9Var.f1) / 1000000.0f);
                    sb.append(", jitter=");
                    sb.append(mw9.V(mw9Var.d1, mw9Var.c1, mw9Var.b1));
                    sb.append("}, sensorGaps={over50ms=");
                    sb.append(mw9Var.g1);
                    sb.append(", over100ms=");
                    sb.append(mw9Var.h1);
                    sb.append("}, callbackIntervalMs={avg=");
                    sb.append(mw9.d(mw9Var.j1, mw9Var.i1));
                    sb.append(", max=");
                    sb.append(((float) mw9Var.k1) / 1000000.0f);
                    sb.append("}");
                    qw9Var.b(sb.toString());
                    mw9Var.O();
                    mw9Var.X0 = l.longValue();
                    mw9Var.Y0 = l.longValue();
                    mw9Var.Z0 = 1L;
                    mw9Var.a1 = elapsedRealtimeNanos;
                }
            }
        }
    }
}
