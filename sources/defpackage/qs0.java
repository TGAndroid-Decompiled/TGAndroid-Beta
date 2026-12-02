package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class qs0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final us0 d;

    public qs0(us0 us0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = us0Var;
                this.c = new float[3];
                return;
            default:
                this.d = us0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        us0 us0Var = this.d;
        switch (b) {
            case 0:
                if (us0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        kw0 kw0Var = us0Var.k;
                        kw0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (us0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        kw0 kw0Var2 = us0Var.k;
                        kw0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        us0 us0Var = this.d;
        switch (b) {
            case 0:
                e00 e00Var = us0Var.m;
                if (e00Var != null) {
                    ol.r(e00Var);
                    us0Var.m = null;
                }
                if (!us0Var.l && us0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = us0Var.c;
                    if (currentTimeMillis < j) {
                        e00 e00Var2 = new e00(this, (byte) 27);
                        us0Var.m = e00Var2;
                        ol.e3(e00Var2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                e00 e00Var3 = us0Var.o;
                if (e00Var3 != null) {
                    ol.r(e00Var3);
                    us0Var.o = null;
                }
                if (!us0Var.l && us0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = us0Var.e;
                    if (currentTimeMillis2 < j2) {
                        e00 e00Var4 = new e00(this, (byte) 28);
                        us0Var.o = e00Var4;
                        ol.e3(e00Var4, j2 - currentTimeMillis2);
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
