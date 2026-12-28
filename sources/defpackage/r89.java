package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class r89 implements SensorEventListener {
    public final w89 a;

    public r89(w89 w89Var) {
        this.a = w89Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        w89 w89Var = this.a;
        w89Var.L6 = f;
        float f2 = fArr[1];
        w89Var.M6 = f2;
        float f3 = fArr[2];
        if (!w89Var.P6) {
            w89Var.N6 = f;
            w89Var.O6 = f2;
            w89Var.P6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
