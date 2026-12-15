package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class b99 implements SensorEventListener {
    public final g99 a;

    public b99(g99 g99Var) {
        this.a = g99Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        g99 g99Var = this.a;
        g99Var.I6 = f;
        float f2 = fArr[1];
        g99Var.J6 = f2;
        float f3 = fArr[2];
        if (!g99Var.M6) {
            g99Var.K6 = f;
            g99Var.L6 = f2;
            g99Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
