package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import org.json.JSONObject;
public final class mt0 implements SensorEventListener {
    public final byte a;
    public long b;
    public float[] c;
    public final qt0 d;

    public mt0(qt0 qt0Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.d = qt0Var;
                this.c = new float[3];
                return;
            default:
                this.d = qt0Var;
                return;
        }
    }

    public final void c() {
        byte b = this.a;
        qt0 qt0Var = this.d;
        switch (b) {
            case 0:
                if (qt0Var.k != null && this.c != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("x", -this.c[0]);
                        jSONObject.put("y", -this.c[1]);
                        jSONObject.put("z", -this.c[2]);
                        dx0 dx0Var = qt0Var.k;
                        dx0Var.c("window.Telegram.WebView.receiveEvent('accelerometer_changed', " + jSONObject + ");");
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            default:
                float[] fArr = this.c;
                if (qt0Var.k != null) {
                    this.b = System.currentTimeMillis();
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("x", fArr[0]);
                        jSONObject2.put("y", fArr[1]);
                        jSONObject2.put("z", fArr[2]);
                        dx0 dx0Var2 = qt0Var.k;
                        dx0Var2.c("window.Telegram.WebView.receiveEvent('gyroscope_changed', " + jSONObject2 + ");");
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
        qt0 qt0Var = this.d;
        switch (b) {
            case 0:
                qz qzVar = qt0Var.m;
                if (qzVar != null) {
                    nm.r(qzVar);
                    qt0Var.m = null;
                }
                if (!qt0Var.l && qt0Var.k != null) {
                    long currentTimeMillis = System.currentTimeMillis() - this.b;
                    this.c = sensorEvent.values;
                    long j = qt0Var.c;
                    if (currentTimeMillis < j) {
                        qz qzVar2 = new qz(this, (byte) 29);
                        qt0Var.m = qzVar2;
                        nm.i3(qzVar2, j - currentTimeMillis);
                        return;
                    }
                    c();
                    return;
                }
                return;
            default:
                nt0 nt0Var = qt0Var.o;
                if (nt0Var != null) {
                    nm.r(nt0Var);
                    qt0Var.o = null;
                }
                if (!qt0Var.l && qt0Var.k != null) {
                    float[] fArr = this.c;
                    float f = fArr[0];
                    float[] fArr2 = sensorEvent.values;
                    fArr[0] = f + fArr2[0];
                    fArr[1] = fArr[1] + fArr2[1];
                    fArr[2] = fArr[2] + fArr2[2];
                    long currentTimeMillis2 = System.currentTimeMillis() - this.b;
                    long j2 = qt0Var.e;
                    if (currentTimeMillis2 < j2) {
                        nt0 nt0Var2 = new nt0(this, (byte) 0);
                        qt0Var.o = nt0Var2;
                        nm.i3(nt0Var2, j2 - currentTimeMillis2);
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
