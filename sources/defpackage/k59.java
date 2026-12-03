package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class k59 implements SensorEventListener {
    public final p59 a;

    public k59(p59 p59Var) {
        this.a = p59Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        p59 p59Var = this.a;
        p59Var.I6 = f;
        float f2 = fArr[1];
        p59Var.J6 = f2;
        float f3 = fArr[2];
        if (!p59Var.M6) {
            p59Var.K6 = f;
            p59Var.L6 = f2;
            p59Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
