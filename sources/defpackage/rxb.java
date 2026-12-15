package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class rxb implements SensorEventListener {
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
                eyb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                eyb.h = ceil;
            }
            long j = 1800;
            if (ceil <= eyb.q) {
                MediaController y = MediaController.y();
                if (y.J) {
                    if (!y.I()) {
                        bb7 bb7Var = y.v0;
                        if (bb7Var != null && (bb7.T4(bb7Var.k) || y.v0.i4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (eyb.j) {
                    eyb.j = false;
                    bm.r(eyb.l);
                }
                if (!eyb.k) {
                    eyb.k = true;
                    pw pwVar = eyb.m;
                    if (Math.abs(eyb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    bm.g3(pwVar, j);
                    return;
                }
                return;
            }
            if (eyb.k) {
                eyb.k = false;
                bm.r(eyb.m);
            }
            if (!eyb.j) {
                eyb.j = true;
                pw pwVar2 = eyb.l;
                if (Math.abs(eyb.i - SystemClock.elapsedRealtime()) < 12000) {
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
