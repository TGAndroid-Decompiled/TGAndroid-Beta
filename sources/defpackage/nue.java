package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class nue implements SensorEventListener {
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
                ave.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                ave.h = ceil;
            }
            long j = 1800;
            if (ceil <= ave.q) {
                MediaController x = MediaController.x();
                if (x.M) {
                    if (!x.I()) {
                        z77 z77Var = x.y0;
                        if (z77Var != null && (z77.f5(z77Var.k) || x.y0.u4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (ave.j) {
                    ave.j = false;
                    pm.r(ave.l);
                }
                if (!ave.k) {
                    ave.k = true;
                    yw ywVar = ave.m;
                    if (Math.abs(ave.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    pm.i3(ywVar, j);
                    return;
                }
                return;
            }
            if (ave.k) {
                ave.k = false;
                pm.r(ave.m);
            }
            if (!ave.j) {
                ave.j = true;
                yw ywVar2 = ave.l;
                if (Math.abs(ave.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                pm.i3(ywVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
