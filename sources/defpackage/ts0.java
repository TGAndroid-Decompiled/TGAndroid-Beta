package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class ts0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final xs0 d;

    public ts0(xs0 xs0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = xs0Var;
                this.c = new float[3];
                return;
            default:
                this.d = xs0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        xs0 xs0Var = this.d;
        switch (b) {
            case 0:
                if (xs0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        mw0 mw0Var = xs0Var.k;
                        mw0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (xs0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        mw0 mw0Var2 = xs0Var.k;
                        mw0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        xs0 xs0Var = this.d;
        switch (b) {
            case 0:
                f00 f00Var = xs0Var.m;
                if (f00Var != null) {
                    hm.r(f00Var);
                    xs0Var.m = null;
                }
                if (!xs0Var.l && xs0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = xs0Var.c;
                    if (currentTimeMillis < j) {
                        f00 f00Var2 = new f00(this, (byte) 27);
                        xs0Var.m = f00Var2;
                        hm.d3(f00Var2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                f00 f00Var3 = xs0Var.o;
                if (f00Var3 != null) {
                    hm.r(f00Var3);
                    xs0Var.o = null;
                }
                if (!xs0Var.l && xs0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = xs0Var.e;
                    if (currentTimeMillis2 < j2) {
                        f00 f00Var4 = new f00(this, (byte) 28);
                        xs0Var.o = f00Var4;
                        hm.d3(f00Var4, j2 - currentTimeMillis2);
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
