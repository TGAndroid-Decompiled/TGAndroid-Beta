package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class ku0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final ou0 d;

    public ku0(ou0 ou0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = ou0Var;
                this.c = new float[3];
                return;
            default:
                this.d = ou0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        ou0 ou0Var = this.d;
        switch (b) {
            case 0:
                if (ou0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        cy0 cy0Var = ou0Var.k;
                        cy0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (ou0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        cy0 cy0Var2 = ou0Var.k;
                        cy0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        ou0 ou0Var = this.d;
        switch (b) {
            case 0:
                f00 f00Var = ou0Var.m;
                if (f00Var != null) {
                    an.r(f00Var);
                    ou0Var.m = null;
                }
                if (!ou0Var.l && ou0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = ou0Var.c;
                    if (currentTimeMillis < j) {
                        f00 f00Var2 = new f00(this, (byte) 29);
                        ou0Var.m = f00Var2;
                        an.i3(f00Var2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                lu0 lu0Var = ou0Var.o;
                if (lu0Var != null) {
                    an.r(lu0Var);
                    ou0Var.o = null;
                }
                if (!ou0Var.l && ou0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = ou0Var.e;
                    if (currentTimeMillis2 < j2) {
                        lu0 lu0Var2 = new lu0(this, (byte) 0);
                        ou0Var.o = lu0Var2;
                        an.i3(lu0Var2, j2 - currentTimeMillis2);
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
