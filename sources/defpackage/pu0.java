package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class pu0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final tu0 d;

    public pu0(tu0 tu0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = tu0Var;
                this.c = new float[3];
                return;
            default:
                this.d = tu0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        tu0 tu0Var = this.d;
        switch (b) {
            case 0:
                if (tu0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        hy0 hy0Var = tu0Var.k;
                        hy0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (tu0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        hy0 hy0Var2 = tu0Var.k;
                        hy0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        tu0 tu0Var = this.d;
        switch (b) {
            case 0:
                h00 h00Var = tu0Var.m;
                if (h00Var != null) {
                    cn.r(h00Var);
                    tu0Var.m = null;
                }
                if (!tu0Var.l && tu0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = tu0Var.c;
                    if (currentTimeMillis < j) {
                        h00 h00Var2 = new h00(this, (byte) 29);
                        tu0Var.m = h00Var2;
                        cn.h3(h00Var2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                qu0 qu0Var = tu0Var.o;
                if (qu0Var != null) {
                    cn.r(qu0Var);
                    tu0Var.o = null;
                }
                if (!tu0Var.l && tu0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = tu0Var.e;
                    if (currentTimeMillis2 < j2) {
                        qu0 qu0Var2 = new qu0(this, (byte) 0);
                        tu0Var.o = qu0Var2;
                        cn.h3(qu0Var2, j2 - currentTimeMillis2);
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
