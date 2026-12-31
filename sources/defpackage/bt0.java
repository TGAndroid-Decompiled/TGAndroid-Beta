package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class bt0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final ft0 d;

    public bt0(ft0 ft0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = ft0Var;
                this.c = new float[3];
                return;
            default:
                this.d = ft0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        ft0 ft0Var = this.d;
        switch (b) {
            case 0:
                if (ft0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        sw0 sw0Var = ft0Var.k;
                        sw0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (ft0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        sw0 sw0Var2 = ft0Var.k;
                        sw0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
                    } catch (Exception unused2) {
                    }
                    fArr[0] = 0.0f;
                    fArr[1] = 0.0f;
                    fArr[2] = 0.0f;
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
        byte b = this.a;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        byte b = this.a;
        ft0 ft0Var = this.d;
        switch (b) {
            case 0:
                mz mzVar = ft0Var.m;
                if (mzVar != null) {
                    pm.r(mzVar);
                    ft0Var.m = null;
                }
                if (!ft0Var.l && ft0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = ft0Var.c;
                    if (currentTimeMillis < j) {
                        mz mzVar2 = new mz(this, (byte) 29);
                        ft0Var.m = mzVar2;
                        pm.i3(mzVar2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                ct0 ct0Var = ft0Var.o;
                if (ct0Var != null) {
                    pm.r(ct0Var);
                    ft0Var.o = null;
                }
                if (!ft0Var.l && ft0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = ft0Var.e;
                    if (currentTimeMillis2 < j2) {
                        ct0 ct0Var2 = new ct0(this, (byte) 0);
                        ft0Var.o = ct0Var2;
                        pm.i3(ct0Var2, j2 - currentTimeMillis2);
                        return;
                    }
                    c();
                    return;
                }
                return;
        }
    }

    private final void a(Sensor sensor, int i) {
    }

    private final void b(Sensor sensor, int i) {
    }
}
