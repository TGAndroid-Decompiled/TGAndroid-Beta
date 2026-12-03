package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class ss0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final vs0 d;

    public ss0(vs0 vs0Var) {
        this.d = vs0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            vs0 vs0Var = this.d;
            if (vs0Var.k != null) {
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
                        lw0 lw0Var = vs0Var.k;
                        lw0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        vs0 vs0Var = this.d;
        f00 f00Var = vs0Var.q;
        if (f00Var != null) {
            pl.r(f00Var);
            vs0Var.q = null;
        }
        if (!vs0Var.l && vs0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = vs0Var.h;
            if (currentTimeMillis < j) {
                f00 f00Var2 = new f00(this, (byte) 29);
                vs0Var.q = f00Var2;
                pl.f3(f00Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
