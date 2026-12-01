package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class psb implements SensorEventListener {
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
                ctb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                ctb.h = ceil;
            }
            long j = 1800;
            if (ceil <= ctb.q) {
                MediaController z = MediaController.z();
                if (z.J) {
                    if (!z.I()) {
                        a87 a87Var = z.v0;
                        if (a87Var != null && (a87.Q4(a87Var.k) || z.v0.g4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (ctb.j) {
                    ctb.j = false;
                    gl.r(ctb.l);
                }
                if (!ctb.k) {
                    ctb.k = true;
                    rv rvVar = ctb.m;
                    if (Math.abs(ctb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    gl.e3(rvVar, j);
                    return;
                }
                return;
            }
            if (ctb.k) {
                ctb.k = false;
                gl.r(ctb.m);
            }
            if (!ctb.j) {
                ctb.j = true;
                rv rvVar2 = ctb.l;
                if (Math.abs(ctb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                gl.e3(rvVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
