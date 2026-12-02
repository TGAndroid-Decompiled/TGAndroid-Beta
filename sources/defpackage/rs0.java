package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class rs0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final us0 d;

    public rs0(us0 us0Var) {
        this.d = us0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            us0 us0Var = this.d;
            if (us0Var.k != null) {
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
                        kw0 kw0Var = us0Var.k;
                        kw0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        us0 us0Var = this.d;
        e00 e00Var = us0Var.q;
        if (e00Var != null) {
            ol.r(e00Var);
            us0Var.q = null;
        }
        if (!us0Var.l && us0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = us0Var.h;
            if (currentTimeMillis < j) {
                e00 e00Var2 = new e00(this, (byte) 29);
                us0Var.q = e00Var2;
                ol.e3(e00Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
