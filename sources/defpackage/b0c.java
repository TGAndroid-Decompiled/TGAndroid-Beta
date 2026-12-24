package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class b0c implements SensorEventListener {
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
                p0c.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                p0c.h = ceil;
            }
            long j = 1800;
            if (ceil <= p0c.q) {
                MediaController y = MediaController.y();
                if (y.J) {
                    if (!y.I()) {
                        fc7 fc7Var = y.v0;
                        if (fc7Var != null && (fc7.b5(fc7Var.k) || y.v0.q4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (p0c.j) {
                    p0c.j = false;
                    bm.r(p0c.l);
                }
                if (!p0c.k) {
                    p0c.k = true;
                    pw pwVar = p0c.m;
                    if (Math.abs(p0c.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    bm.h3(pwVar, j);
                    return;
                }
                return;
            }
            if (p0c.k) {
                p0c.k = false;
                bm.r(p0c.m);
            }
            if (!p0c.j) {
                p0c.j = true;
                pw pwVar2 = p0c.l;
                if (Math.abs(p0c.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                bm.h3(pwVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
