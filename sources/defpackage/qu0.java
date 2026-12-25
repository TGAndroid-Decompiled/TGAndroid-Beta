package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class qu0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final su0 d;

    public qu0(su0 su0Var) {
        this.d = su0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            su0 su0Var = this.d;
            if (su0Var.k != null) {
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
                        gy0 gy0Var = su0Var.k;
                        gy0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        su0 su0Var = this.d;
        pu0 pu0Var = su0Var.q;
        if (pu0Var != null) {
            cn.r(pu0Var);
            su0Var.q = null;
        }
        if (!su0Var.l && su0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = su0Var.h;
            if (currentTimeMillis < j) {
                pu0 pu0Var2 = new pu0(this, (byte) 1);
                su0Var.q = pu0Var2;
                cn.h3(pu0Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
