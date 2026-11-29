package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class mqb implements SensorEventListener {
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
                brb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                brb.h = ceil;
            }
            long j = 1800;
            if (ceil <= brb.q) {
                MediaController z = MediaController.z();
                if (z.J) {
                    if (!z.I()) {
                        s67 s67Var = z.v0;
                        if (s67Var != null && (s67.Q4(s67Var.k) || z.v0.g4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (brb.j) {
                    brb.j = false;
                    hm.r(brb.l);
                }
                if (!brb.k) {
                    brb.k = true;
                    sw swVar = brb.m;
                    if (Math.abs(brb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    hm.d3(swVar, j);
                    return;
                }
                return;
            }
            if (brb.k) {
                brb.k = false;
                hm.r(brb.m);
            }
            if (!brb.j) {
                brb.j = true;
                sw swVar2 = brb.l;
                if (Math.abs(brb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                hm.d3(swVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
