package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class mu0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final ou0 d;

    public mu0(ou0 ou0Var) {
        this.d = ou0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            ou0 ou0Var = this.d;
            if (ou0Var.k != null) {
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
                        cy0 cy0Var = ou0Var.k;
                        cy0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        ou0 ou0Var = this.d;
        lu0 lu0Var = ou0Var.q;
        if (lu0Var != null) {
            an.r(lu0Var);
            ou0Var.q = null;
        }
        if (!ou0Var.l && ou0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = ou0Var.h;
            if (currentTimeMillis < j) {
                lu0 lu0Var2 = new lu0(this, (byte) 1);
                ou0Var.q = lu0Var2;
                an.i3(lu0Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
