package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class i29 implements SensorEventListener {
    public final n29 a;

    public i29(n29 n29Var) {
        this.a = n29Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        n29 n29Var = this.a;
        n29Var.I6 = f;
        float f2 = fArr[1];
        n29Var.J6 = f2;
        float f3 = fArr[2];
        if (!n29Var.M6) {
            n29Var.K6 = f;
            n29Var.L6 = f2;
            n29Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
