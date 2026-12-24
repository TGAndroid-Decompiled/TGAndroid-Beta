package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class ru0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final tu0 d;

    public ru0(tu0 tu0Var) {
        this.d = tu0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            tu0 tu0Var = this.d;
            if (tu0Var.k != null) {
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
                        hy0 hy0Var = tu0Var.k;
                        hy0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        tu0 tu0Var = this.d;
        qu0 qu0Var = tu0Var.q;
        if (qu0Var != null) {
            cn.r(qu0Var);
            tu0Var.q = null;
        }
        if (!tu0Var.l && tu0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = tu0Var.h;
            if (currentTimeMillis < j) {
                qu0 qu0Var2 = new qu0(this, (byte) 1);
                tu0Var.q = qu0Var2;
                cn.h3(qu0Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
