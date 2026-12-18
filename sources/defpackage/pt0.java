package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class pt0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final tt0 d;

    public pt0(tt0 tt0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = tt0Var;
                this.c = new float[3];
                return;
            default:
                this.d = tt0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        tt0 tt0Var = this.d;
        switch (b) {
            case 0:
                if (tt0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        ix0 ix0Var = tt0Var.k;
                        ix0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (tt0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        ix0 ix0Var2 = tt0Var.k;
                        ix0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        tt0 tt0Var = this.d;
        switch (b) {
            case 0:
                a00 a00Var = tt0Var.m;
                if (a00Var != null) {
                    cm.r(a00Var);
                    tt0Var.m = null;
                }
                if (!tt0Var.l && tt0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = tt0Var.c;
                    if (currentTimeMillis < j) {
                        a00 a00Var2 = new a00(this, (byte) 27);
                        tt0Var.m = a00Var2;
                        cm.g3(a00Var2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                a00 a00Var3 = tt0Var.o;
                if (a00Var3 != null) {
                    cm.r(a00Var3);
                    tt0Var.o = null;
                }
                if (!tt0Var.l && tt0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = tt0Var.e;
                    if (currentTimeMillis2 < j2) {
                        a00 a00Var4 = new a00(this, (byte) 28);
                        tt0Var.o = a00Var4;
                        cm.g3(a00Var4, j2 - currentTimeMillis2);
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
