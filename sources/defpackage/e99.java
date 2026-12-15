package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class e99 implements SensorEventListener {
    public final j99 a;

    public e99(j99 j99Var) {
        this.a = j99Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        j99 j99Var = this.a;
        j99Var.I6 = f;
        float f2 = fArr[1];
        j99Var.J6 = f2;
        float f3 = fArr[2];
        if (!j99Var.M6) {
            j99Var.K6 = f;
            j99Var.L6 = f2;
            j99Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
