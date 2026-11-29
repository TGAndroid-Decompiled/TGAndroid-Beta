package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class kdf {
    public final byte a;
    public final zv6 b;

    public kdf(zv6 zv6Var, byte b) {
        this.a = b;
        this.b = zv6Var;
    }

    public final void a(ch9 ch9Var) {
        byte b = this.a;
        zv6 zv6Var = this.b;
        xkd xkdVar = (xkd) ch9Var;
        switch (b) {
            case 0:
                Status a = xkdVar.a();
                int i = a.a;
                if (i != 0) {
                    hg6 hg6Var = zv6Var.a;
                    String str = a.b;
                    Log.w(hg6Var.a, hg6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                zv6Var.l = null;
                if (!zv6Var.h.isEmpty()) {
                    tb9 tb9Var = zv6Var.i;
                    by3 by3Var = zv6Var.j;
                    tb9Var.removeCallbacks(by3Var);
                    tb9Var.postDelayed(by3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = xkdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    hg6 hg6Var2 = zv6Var.a;
                    String str2 = a2.b;
                    Log.w(hg6Var2.a, hg6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                zv6Var.k = null;
                if (!zv6Var.h.isEmpty()) {
                    tb9 tb9Var2 = zv6Var.i;
                    by3 by3Var2 = zv6Var.j;
                    tb9Var2.removeCallbacks(by3Var2);
                    tb9Var2.postDelayed(by3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
