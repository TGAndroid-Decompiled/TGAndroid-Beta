package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class f99 implements SensorEventListener {
    public final k99 a;

    public f99(k99 k99Var) {
        this.a = k99Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        k99 k99Var = this.a;
        k99Var.I6 = f;
        float f2 = fArr[1];
        k99Var.J6 = f2;
        float f3 = fArr[2];
        if (!k99Var.M6) {
            k99Var.K6 = f;
            k99Var.L6 = f2;
            k99Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
