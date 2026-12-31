package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class dt0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final ft0 d;

    public dt0(ft0 ft0Var) {
        this.d = ft0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            ft0 ft0Var = this.d;
            if (ft0Var.k != null) {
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
                        sw0 sw0Var = ft0Var.k;
                        sw0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        ft0 ft0Var = this.d;
        ct0 ct0Var = ft0Var.q;
        if (ct0Var != null) {
            pm.r(ct0Var);
            ft0Var.q = null;
        }
        if (!ft0Var.l && ft0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = ft0Var.h;
            if (currentTimeMillis < j) {
                ct0 ct0Var2 = new ct0(this, (byte) 1);
                ft0Var.q = ct0Var2;
                pm.i3(ct0Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
