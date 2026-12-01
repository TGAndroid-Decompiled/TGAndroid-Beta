package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class msb implements SensorEventListener {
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
                zsb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                zsb.h = ceil;
            }
            long j = 1800;
            if (ceil <= zsb.q) {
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
                if (zsb.j) {
                    zsb.j = false;
                    gl.r(zsb.l);
                }
                if (!zsb.k) {
                    zsb.k = true;
                    rv rvVar = zsb.m;
                    if (Math.abs(zsb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    gl.e3(rvVar, j);
                    return;
                }
                return;
            }
            if (zsb.k) {
                zsb.k = false;
                gl.r(zsb.m);
            }
            if (!zsb.j) {
                zsb.j = true;
                rv rvVar2 = zsb.l;
                if (Math.abs(zsb.i - SystemClock.elapsedRealtime()) < 12000) {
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
