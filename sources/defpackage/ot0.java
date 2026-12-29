package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class ot0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final qt0 d;

    public ot0(qt0 qt0Var) {
        this.d = qt0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            qt0 qt0Var = this.d;
            if (qt0Var.k != null) {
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
                        dx0 dx0Var = qt0Var.k;
                        dx0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        qt0 qt0Var = this.d;
        nt0 nt0Var = qt0Var.q;
        if (nt0Var != null) {
            nm.r(nt0Var);
            qt0Var.q = null;
        }
        if (!qt0Var.l && qt0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = qt0Var.h;
            if (currentTimeMillis < j) {
                nt0 nt0Var2 = new nt0(this, (byte) 1);
                qt0Var.q = nt0Var2;
                nm.i3(nt0Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
