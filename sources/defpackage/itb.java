package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class itb implements SensorEventListener {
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
                wtb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                wtb.h = ceil;
            }
            long j = 1800;
            if (ceil <= wtb.q) {
                MediaController y = MediaController.y();
                if (y.J) {
                    if (!y.H()) {
                        s87 s87Var = y.v0;
                        if (s87Var != null && (s87.Q4(s87Var.k) || y.v0.g4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (wtb.j) {
                    wtb.j = false;
                    ol.r(wtb.l);
                }
                if (!wtb.k) {
                    wtb.k = true;
                    ew ewVar = wtb.m;
                    if (Math.abs(wtb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    ol.e3(ewVar, j);
                    return;
                }
                return;
            }
            if (wtb.k) {
                wtb.k = false;
                ol.r(wtb.m);
            }
            if (!wtb.j) {
                wtb.j = true;
                ew ewVar2 = wtb.l;
                if (Math.abs(wtb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                ol.e3(ewVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
