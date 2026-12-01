package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import org.json.JSONObject;
public final class fs0 implements SensorEventListener {
    public long a;
    public float[] b;
    public float[] c;
    public final is0 d;

    public fs0(is0 is0Var) {
        this.d = is0Var;
    }

    public final void a() {
        if (this.b != null && this.c != null) {
            is0 is0Var = this.d;
            if (is0Var.k != null) {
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
                        yv0 yv0Var = is0Var.k;
                        yv0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        is0 is0Var = this.d;
        rz rzVar = is0Var.q;
        if (rzVar != null) {
            gl.r(rzVar);
            is0Var.q = null;
        }
        if (!is0Var.l && is0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (sensorEvent.sensor.getType() == 1) {
                this.b = sensorEvent.values;
            }
            if (sensorEvent.sensor.getType() == 2) {
                this.c = sensorEvent.values;
            }
            long j = is0Var.h;
            if (currentTimeMillis < j) {
                rz rzVar2 = new rz(this, (byte) 29);
                is0Var.q = rzVar2;
                gl.e3(rzVar2, j - currentTimeMillis);
                return;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
