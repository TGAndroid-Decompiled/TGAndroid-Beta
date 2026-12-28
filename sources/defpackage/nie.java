package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class nie implements SensorEventListener {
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
                aje.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                aje.h = ceil;
            }
            long j = 1800;
            if (ceil <= aje.q) {
                MediaController x = MediaController.x();
                if (x.M) {
                    if (!x.I()) {
                        xa7 xa7Var = x.y0;
                        if (xa7Var != null && (xa7.e5(xa7Var.k) || x.y0.t4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (aje.j) {
                    aje.j = false;
                    nm.r(aje.l);
                }
                if (!aje.k) {
                    aje.k = true;
                    bx bxVar = aje.m;
                    if (Math.abs(aje.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    nm.i3(bxVar, j);
                    return;
                }
                return;
            }
            if (aje.k) {
                aje.k = false;
                nm.r(aje.m);
            }
            if (!aje.j) {
                aje.j = true;
                bx bxVar2 = aje.l;
                if (Math.abs(aje.i - SystemClock.elapsedRealtime()) < 12000) {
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
