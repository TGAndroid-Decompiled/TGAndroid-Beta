package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
public final class p49 implements SensorEventListener {
    public final u49 a;

    public p49(u49 u49Var) {
        this.a = u49Var;
    }

    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        u49 u49Var = this.a;
        u49Var.I6 = f;
        float f2 = fArr[1];
        u49Var.J6 = f2;
        float f3 = fArr[2];
        if (!u49Var.M6) {
            u49Var.K6 = f;
            u49Var.L6 = f2;
            u49Var.M6 = true;
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
