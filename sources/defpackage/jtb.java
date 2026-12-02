package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class jtb implements SensorEventListener {
    @Override
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float ceil;
        float f = sensorEvent.values[0];
        if (f <= 0.0f) {
            f = 0.1f;
        }
        if (!a.x && a.w) {
            if (f > 500.0f) {
                ceil = 1.0f;
                xtb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                xtb.h = ceil;
            }
            long j = 1800;
            if (ceil <= xtb.q) {
                MediaController y = MediaController.y();
                if (y.J) {
                    if (!y.H()) {
                        t87 t87Var = y.v0;
                        if (t87Var != null && (t87.Q4(t87Var.k) || y.v0.g4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (xtb.j) {
                    xtb.j = false;
                    ol.r(xtb.l);
                }
                if (!xtb.k) {
                    xtb.k = true;
                    ew ewVar = xtb.m;
                    if (Math.abs(xtb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    ol.e3(ewVar, j);
                    return;
                }
                return;
            }
            if (xtb.k) {
                xtb.k = false;
                ol.r(xtb.m);
            }
            if (!xtb.j) {
                xtb.j = true;
                ew ewVar2 = xtb.l;
                if (Math.abs(xtb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                ol.e3(ewVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
