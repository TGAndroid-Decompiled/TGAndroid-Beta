package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class jtb implements SensorEventListener {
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
                MediaController z = MediaController.z();
                if (z.J) {
                    if (!z.I()) {
                        u87 u87Var = z.v0;
                        if (u87Var != null && (u87.R4(u87Var.k) || z.v0.h4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (wtb.j) {
                    wtb.j = false;
                    pl.r(wtb.l);
                }
                if (!wtb.k) {
                    wtb.k = true;
                    fw fwVar = wtb.m;
                    if (Math.abs(wtb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    pl.f3(fwVar, j);
                    return;
                }
                return;
            }
            if (wtb.k) {
                wtb.k = false;
                pl.r(wtb.m);
            }
            if (!wtb.j) {
                wtb.j = true;
                fw fwVar2 = wtb.l;
                if (Math.abs(wtb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                pl.f3(fwVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
