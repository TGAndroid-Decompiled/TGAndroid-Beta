package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class rsb implements SensorEventListener {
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
                etb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                etb.h = ceil;
            }
            long j = 1800;
            if (ceil <= etb.q) {
                MediaController z = MediaController.z();
                if (z.J) {
                    if (!z.I()) {
                        z77 z77Var = z.v0;
                        if (z77Var != null && (z77.Q4(z77Var.k) || z.v0.g4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (etb.j) {
                    etb.j = false;
                    gl.r(etb.l);
                }
                if (!etb.k) {
                    etb.k = true;
                    rv rvVar = etb.m;
                    if (Math.abs(etb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    gl.e3(rvVar, j);
                    return;
                }
                return;
            }
            if (etb.k) {
                etb.k = false;
                gl.r(etb.m);
            }
            if (!etb.j) {
                etb.j = true;
                rv rvVar2 = etb.l;
                if (Math.abs(etb.i - SystemClock.elapsedRealtime()) < 12000) {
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
