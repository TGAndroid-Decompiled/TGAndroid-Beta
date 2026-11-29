package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class r29 implements SensorEventListener {
    public final w29 a;

    public r29(w29 w29Var) {
        this.a = w29Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        w29 w29Var = this.a;
        w29Var.I6 = f;
        float f2 = fArr[1];
        w29Var.J6 = f2;
        float f3 = fArr[2];
        if (!w29Var.M6) {
            w29Var.K6 = f;
            w29Var.L6 = f2;
            w29Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
