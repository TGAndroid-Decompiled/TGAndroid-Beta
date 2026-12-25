package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class ou0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final su0 d;

    public ou0(su0 su0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = su0Var;
                this.c = new float[3];
                return;
            default:
                this.d = su0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        su0 su0Var = this.d;
        switch (b) {
            case 0:
                if (su0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        gy0 gy0Var = su0Var.k;
                        gy0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (su0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        gy0 gy0Var2 = su0Var.k;
                        gy0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        su0 su0Var = this.d;
        switch (b) {
            case 0:
                h00 h00Var = su0Var.m;
                if (h00Var != null) {
                    cn.r(h00Var);
                    su0Var.m = null;
                }
                if (!su0Var.l && su0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = su0Var.c;
                    if (currentTimeMillis < j) {
                        h00 h00Var2 = new h00(this, (byte) 29);
                        su0Var.m = h00Var2;
                        cn.h3(h00Var2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                pu0 pu0Var = su0Var.o;
                if (pu0Var != null) {
                    cn.r(pu0Var);
                    su0Var.o = null;
                }
                if (!su0Var.l && su0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = su0Var.e;
                    if (currentTimeMillis2 < j2) {
                        pu0 pu0Var2 = new pu0(this, (byte) 0);
                        su0Var.o = pu0Var2;
                        cn.h3(pu0Var2, j2 - currentTimeMillis2);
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
