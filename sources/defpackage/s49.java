package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class s49 implements SensorEventListener {
    public final x49 a;

    public s49(x49 x49Var) {
        this.a = x49Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        x49 x49Var = this.a;
        x49Var.I6 = f;
        float f2 = fArr[1];
        x49Var.J6 = f2;
        float f3 = fArr[2];
        if (!x49Var.M6) {
            x49Var.K6 = f;
            x49Var.L6 = f2;
            x49Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
