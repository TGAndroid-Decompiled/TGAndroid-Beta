package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class krb implements SensorEventListener {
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
                xrb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                xrb.h = ceil;
            }
            long j = 1800;
            if (ceil <= xrb.q) {
                MediaController z = MediaController.z();
                if (z.J) {
                    if (!z.I()) {
                        a77 a77Var = z.v0;
                        if (a77Var != null && (a77.Q4(a77Var.k) || z.v0.g4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (xrb.j) {
                    xrb.j = false;
                    hl.r(xrb.l);
                }
                if (!xrb.k) {
                    xrb.k = true;
                    sv svVar = xrb.m;
                    if (Math.abs(xrb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    hl.e3(svVar, j);
                    return;
                }
                return;
            }
            if (xrb.k) {
                xrb.k = false;
                hl.r(xrb.m);
            }
            if (!xrb.j) {
                xrb.j = true;
                sv svVar2 = xrb.l;
                if (Math.abs(xrb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                hl.e3(svVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
