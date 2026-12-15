package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class alf {
    public final byte a;
    public final g07 b;

    public alf(g07 g07Var, byte b) {
        this.a = b;
        this.b = g07Var;
    }

    public final void a(dn9 dn9Var) {
        byte b = this.a;
        g07 g07Var = this.b;
        psd psdVar = (psd) dn9Var;
        switch (b) {
            case 0:
                Status a = psdVar.a();
                int i = a.a;
                if (i != 0) {
                    bl6 bl6Var = g07Var.a;
                    String str = a.b;
                    Log.w(bl6Var.a, bl6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                g07Var.l = null;
                if (!g07Var.h.isEmpty()) {
                    ai9 ai9Var = g07Var.i;
                    wz3 wz3Var = g07Var.j;
                    ai9Var.removeCallbacks(wz3Var);
                    ai9Var.postDelayed(wz3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = psdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    bl6 bl6Var2 = g07Var.a;
                    String str2 = a2.b;
                    Log.w(bl6Var2.a, bl6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                g07Var.k = null;
                if (!g07Var.h.isEmpty()) {
                    ai9 ai9Var2 = g07Var.i;
                    wz3 wz3Var2 = g07Var.j;
                    ai9Var2.removeCallbacks(wz3Var2);
                    ai9Var2.postDelayed(wz3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
