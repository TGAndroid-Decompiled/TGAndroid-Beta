package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class ka9 implements SensorEventListener {
    public final pa9 a;

    public ka9(pa9 pa9Var) {
        this.a = pa9Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        pa9 pa9Var = this.a;
        pa9Var.Q6 = f;
        float f2 = fArr[1];
        pa9Var.R6 = f2;
        float f3 = fArr[2];
        if (!pa9Var.U6) {
            pa9Var.S6 = f;
            pa9Var.T6 = f2;
            pa9Var.U6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
