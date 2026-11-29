package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class us0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final xs0 d;

    public us0(xs0 xs0Var) {
        this.d = xs0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            xs0 xs0Var = this.d;
            if (xs0Var.k != null) {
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
                        mw0 mw0Var = xs0Var.k;
                        mw0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        xs0 xs0Var = this.d;
        f00 f00Var = xs0Var.q;
        if (f00Var != null) {
            hm.r(f00Var);
            xs0Var.q = null;
        }
        if (!xs0Var.l && xs0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = xs0Var.h;
            if (currentTimeMillis < j) {
                f00 f00Var2 = new f00(this, (byte) 29);
                xs0Var.q = f00Var2;
                hm.d3(f00Var2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
