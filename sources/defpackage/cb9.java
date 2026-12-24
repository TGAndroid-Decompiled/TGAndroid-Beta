package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class cb9 implements SensorEventListener {
    public final hb9 a;

    public cb9(hb9 hb9Var) {
        this.a = hb9Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        hb9 hb9Var = this.a;
        hb9Var.I6 = f;
        float f2 = fArr[1];
        hb9Var.J6 = f2;
        float f3 = fArr[2];
        if (!hb9Var.M6) {
            hb9Var.K6 = f;
            hb9Var.L6 = f2;
            hb9Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
