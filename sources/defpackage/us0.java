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
    public float[] d;
    public final vs0 e;

    public us0(vs0 vs0Var) {
        this.e = vs0Var;
    }

    public final void a() {
        if (this.b != null) {
            vs0 vs0Var = this.e;
            if (vs0Var.k != null) {
                this.a = System.currentTimeMillis();
                float[] fArr = this.c;
                if (fArr == null) {
                    fArr = new float[9];
                    this.c = fArr;
                }
                float[] fArr2 = this.d;
                if (fArr2 == null) {
                    fArr2 = new float[4];
                    this.d = fArr2;
                }
                float[] fArr3 = this.b;
                if (fArr3.length > 4) {
                    System.arraycopy(fArr3, 0, fArr2, 0, 4);
                    SensorManager.getRotationMatrixFromVector(this.c, this.d);
                } else {
                    SensorManager.getRotationMatrixFromVector(fArr, fArr3);
                }
                float[] fArr4 = new float[3];
                SensorManager.getOrientation(this.c, fArr4);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("absolute", false);
                    jSONObject.put("alpha", -fArr4[0]);
                    jSONObject.put("beta", -fArr4[1]);
                    jSONObject.put("gamma", fArr4[2]);
                    lw0 lw0Var = vs0Var.k;
                    lw0Var.c("window.Telegram.WebView.receiveEvent('device_orientation_changed', " + jSONObject + ");");
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        vs0 vs0Var = this.e;
        ts0 ts0Var = vs0Var.s;
        if (ts0Var != null) {
            pl.r(ts0Var);
            vs0Var.s = null;
        }
        if (!vs0Var.l && vs0Var.k != null) {
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            long j = vs0Var.j;
            if (currentTimeMillis < j) {
                ts0 ts0Var2 = new ts0(this, (byte) 0);
                vs0Var.s = ts0Var2;
                pl.f3(ts0Var2, j - currentTimeMillis);
                return;
            }
            if (sensorEvent.sensor.getType() == 15) {
                this.b = sensorEvent.values;
            }
            a();
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
