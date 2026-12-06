package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class evb implements SensorEventListener {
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
                svb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                svb.h = ceil;
            }
            long j = 1800;
            if (ceil <= svb.q) {
                MediaController z = MediaController.z();
                if (z.J) {
                    if (!z.I()) {
                        k97 k97Var = z.v0;
                        if (k97Var != null && (k97.R4(k97Var.k) || z.v0.h4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (svb.j) {
                    svb.j = false;
                    ul.r(svb.l);
                }
                if (!svb.k) {
                    svb.k = true;
                    kw kwVar = svb.m;
                    if (Math.abs(svb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    ul.f3(kwVar, j);
                    return;
                }
                return;
            }
            if (svb.k) {
                svb.k = false;
                ul.r(svb.m);
            }
            if (!svb.j) {
                svb.j = true;
                kw kwVar2 = svb.l;
                if (Math.abs(svb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                ul.f3(kwVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
