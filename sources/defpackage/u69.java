package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class u69 implements SensorEventListener {
    public final z69 a;

    public u69(z69 z69Var) {
        this.a = z69Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        z69 z69Var = this.a;
        z69Var.I6 = f;
        float f2 = fArr[1];
        z69Var.J6 = f2;
        float f3 = fArr[2];
        if (!z69Var.M6) {
            z69Var.K6 = f;
            z69Var.L6 = f2;
            z69Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
