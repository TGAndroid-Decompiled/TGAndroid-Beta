package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class txb implements SensorEventListener {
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
                gyb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                gyb.h = ceil;
            }
            long j = 1800;
            if (ceil <= gyb.q) {
                MediaController y = MediaController.y();
                if (y.J) {
                    if (!y.I()) {
                        db7 db7Var = y.v0;
                        if (db7Var != null && (db7.T4(db7Var.k) || y.v0.i4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (gyb.j) {
                    gyb.j = false;
                    bm.r(gyb.l);
                }
                if (!gyb.k) {
                    gyb.k = true;
                    pw pwVar = gyb.m;
                    if (Math.abs(gyb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    bm.g3(pwVar, j);
                    return;
                }
                return;
            }
            if (gyb.k) {
                gyb.k = false;
                bm.r(gyb.m);
            }
            if (!gyb.j) {
                gyb.j = true;
                pw pwVar2 = gyb.l;
                if (Math.abs(gyb.i - SystemClock.elapsedRealtime()) < 12000) {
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
