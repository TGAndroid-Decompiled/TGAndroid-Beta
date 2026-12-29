package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class lle implements SensorEventListener {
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
                yle.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                yle.h = ceil;
            }
            long j = 1800;
            if (ceil <= yle.q) {
                MediaController x = MediaController.x();
                if (x.M) {
                    if (!x.I()) {
                        dc7 dc7Var = x.y0;
                        if (dc7Var != null && (dc7.f5(dc7Var.k) || x.y0.u4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (yle.j) {
                    yle.j = false;
                    nm.r(yle.l);
                }
                if (!yle.k) {
                    yle.k = true;
                    bx bxVar = yle.m;
                    if (Math.abs(yle.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    nm.i3(bxVar, j);
                    return;
                }
                return;
            }
            if (yle.k) {
                yle.k = false;
                nm.r(yle.m);
            }
            if (!yle.j) {
                yle.j = true;
                bx bxVar2 = yle.l;
                if (Math.abs(yle.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                nm.i3(bxVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
