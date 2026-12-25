package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class q6c implements SensorEventListener {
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
                d7c.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                d7c.h = ceil;
            }
            long j = 1800;
            if (ceil <= d7c.q) {
                MediaController x = MediaController.x();
                if (x.M) {
                    if (!x.I()) {
                        qh7 qh7Var = x.y0;
                        if (qh7Var != null && (qh7.d5(qh7Var.k) || x.y0.s4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (d7c.j) {
                    d7c.j = false;
                    cn.r(d7c.l);
                }
                if (!d7c.k) {
                    d7c.k = true;
                    rx rxVar = d7c.m;
                    if (Math.abs(d7c.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    cn.h3(rxVar, j);
                    return;
                }
                return;
            }
            if (d7c.k) {
                d7c.k = false;
                cn.r(d7c.m);
            }
            if (!d7c.j) {
                d7c.j = true;
                rx rxVar2 = d7c.l;
                if (Math.abs(d7c.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                cn.h3(rxVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
