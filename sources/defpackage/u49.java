package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class u49 implements SensorEventListener {
    public final z49 a;

    public u49(z49 z49Var) {
        this.a = z49Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        z49 z49Var = this.a;
        z49Var.I6 = f;
        float f2 = fArr[1];
        z49Var.J6 = f2;
        float f3 = fArr[2];
        if (!z49Var.M6) {
            z49Var.K6 = f;
            z49Var.L6 = f2;
            z49Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
