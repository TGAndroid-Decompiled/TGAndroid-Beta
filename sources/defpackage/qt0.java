package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class qt0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final tt0 d;

    public qt0(tt0 tt0Var) {
        this.d = tt0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            tt0 tt0Var = this.d;
            if (tt0Var.k != null) {
                this.a = System.currentTimeMillis();
                float[] fArr = new float[9];
                if (SensorManager.getRotationMatrix(fArr, new float[9], this.b, this.c)) {
                    float[] fArr2 = new float[3];
                    SensorManager.getOrientation(fArr, fArr2);
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("absolute", true);
                        jSONObject.put("alpha", -fArr2[0]);
                        jSONObject.put("beta", -fArr2[1]);
                        jSONObject.put("gamma", fArr2[2]);
                        ix0 ix0Var = tt0Var.k;
                        ix0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        tt0 tt0Var = this.d;
        a00 a00Var = tt0Var.q;
        if (a00Var != null) {
            cm.r(a00Var);
            tt0Var.q = null;
        }
        if (!tt0Var.l && tt0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = tt0Var.h;
            if (currentTimeMillis < j) {
                a00 a00Var2 = new a00(this, (byte) 29);
                tt0Var.q = a00Var2;
                cm.g3(a00Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
