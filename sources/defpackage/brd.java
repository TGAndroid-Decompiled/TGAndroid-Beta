package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class brd implements SensorEventListener {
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
                ord.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                ord.h = ceil;
            }
            long j = 1800;
            if (ceil <= ord.q) {
                MediaController x = MediaController.x();
                if (x.M) {
                    if (!x.I()) {
                        vh7 vh7Var = x.y0;
                        if (vh7Var != null && (vh7.d5(vh7Var.k) || x.y0.s4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (ord.j) {
                    ord.j = false;
                    an.r(ord.l);
                }
                if (!ord.k) {
                    ord.k = true;
                    px pxVar = ord.m;
                    if (Math.abs(ord.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    an.i3(pxVar, j);
                    return;
                }
                return;
            }
            if (ord.k) {
                ord.k = false;
                an.r(ord.m);
            }
            if (!ord.j) {
                ord.j = true;
                px pxVar2 = ord.l;
                if (Math.abs(ord.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                an.i3(pxVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
