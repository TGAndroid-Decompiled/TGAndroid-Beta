package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class sff {
    public final byte a;
    public final gx6 b;

    public sff(gx6 gx6Var, byte b) {
        this.a = b;
        this.b = gx6Var;
    }

    public final void a(dj9 dj9Var) {
        byte b = this.a;
        gx6 gx6Var = this.b;
        hnd hndVar = (hnd) dj9Var;
        switch (b) {
            case 0:
                Status a = hndVar.a();
                int i = a.a;
                if (i != 0) {
                    ph6 ph6Var = gx6Var.a;
                    String str = a.b;
                    Log.w(ph6Var.a, ph6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                gx6Var.l = null;
                if (!gx6Var.h.isEmpty()) {
                    ud9 ud9Var = gx6Var.i;
                    fy3 fy3Var = gx6Var.j;
                    ud9Var.removeCallbacks(fy3Var);
                    ud9Var.postDelayed(fy3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = hndVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ph6 ph6Var2 = gx6Var.a;
                    String str2 = a2.b;
                    Log.w(ph6Var2.a, ph6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                gx6Var.k = null;
                if (!gx6Var.h.isEmpty()) {
                    ud9 ud9Var2 = gx6Var.i;
                    fy3 fy3Var2 = gx6Var.j;
                    ud9Var2.removeCallbacks(fy3Var2);
                    ud9Var2.postDelayed(fy3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
