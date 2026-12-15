package defpackage;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
public final class ixb implements SensorEventListener {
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
                vxb.h = 1.0f;
            } else {
                ceil = ((float) Math.ceil((Math.log(f) * 9.932299613952637d) + 27.05900001525879d)) / 100.0f;
                vxb.h = ceil;
            }
            long j = 1800;
            if (ceil <= vxb.q) {
                MediaController y = MediaController.y();
                if (y.J) {
                    if (!y.I()) {
                        xa7 xa7Var = y.v0;
                        if (xa7Var != null && (xa7.T4(xa7Var.k) || y.v0.i4())) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                if (vxb.j) {
                    vxb.j = false;
                    bm.r(vxb.l);
                }
                if (!vxb.k) {
                    vxb.k = true;
                    pw pwVar = vxb.m;
                    if (Math.abs(vxb.i - SystemClock.elapsedRealtime()) < 12000) {
                        j = 12000;
                    }
                    bm.g3(pwVar, j);
                    return;
                }
                return;
            }
            if (vxb.k) {
                vxb.k = false;
                bm.r(vxb.m);
            }
            if (!vxb.j) {
                vxb.j = true;
                pw pwVar2 = vxb.l;
                if (Math.abs(vxb.i - SystemClock.elapsedRealtime()) < 12000) {
                    j = 12000;
                }
                bm.g3(pwVar2, j);
            }
        }
    }

    @Override
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
