package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class pxb implements SensorEventListener {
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
                cyb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                cyb.h = ceil;
            }
            long j = 1800;
            if (ceil <= cyb.q) {
                MediaController y = MediaController.y();
                if (y.J) {
                    if (!y.I()) {
                        ab7 ab7Var = y.v0;
                        if (ab7Var != null && (ab7.T4(ab7Var.k) || y.v0.i4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (cyb.j) {
                    cyb.j = false;
                    bm.r(cyb.l);
                }
                if (!cyb.k) {
                    cyb.k = true;
                    pw pwVar = cyb.m;
                    if (Math.abs(cyb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    bm.g3(pwVar, j);
                    return;
                }
                return;
            }
            if (cyb.k) {
                cyb.k = false;
                bm.r(cyb.m);
            }
            if (!cyb.j) {
                cyb.j = true;
                pw pwVar2 = cyb.l;
                if (Math.abs(cyb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                bm.g3(pwVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
