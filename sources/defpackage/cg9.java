package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class cg9 implements SensorEventListener {
    public final hg9 a;

    public cg9(hg9 hg9Var) {
        this.a = hg9Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        hg9 hg9Var = this.a;
        hg9Var.L6 = f;
        float f2 = fArr[1];
        hg9Var.M6 = f2;
        float f3 = fArr[2];
        if (!hg9Var.P6) {
            hg9Var.N6 = f;
            hg9Var.O6 = f2;
            hg9Var.P6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
