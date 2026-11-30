package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class bqb implements SensorEventListener {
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
                pqb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                pqb.h = ceil;
            }
            long j = 1800;
            if (ceil <= pqb.q) {
                MediaController z = MediaController.z();
                if (z.J) {
                    if (!z.I()) {
                        y57 y57Var = z.v0;
                        if (y57Var != null && (y57.Q4(y57Var.k) || z.v0.g4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (pqb.j) {
                    pqb.j = false;
                    gl.r(pqb.l);
                }
                if (!pqb.k) {
                    pqb.k = true;
                    sv svVar = pqb.m;
                    if (Math.abs(pqb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    gl.e3(svVar, j);
                    return;
                }
                return;
            }
            if (pqb.k) {
                pqb.k = false;
                gl.r(pqb.m);
            }
            if (!pqb.j) {
                pqb.j = true;
                sv svVar2 = pqb.l;
                if (Math.abs(pqb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                gl.e3(svVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
