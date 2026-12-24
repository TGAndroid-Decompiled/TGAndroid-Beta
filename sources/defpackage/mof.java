package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class mof {
    public final byte a;
    public final l17 b;

    public mof(l17 l17Var, byte b) {
        this.a = b;
        this.b = l17Var;
    }

    public final void a(cp9 cp9Var) {
        byte b = this.a;
        l17 l17Var = this.b;
        cwd cwdVar = (cwd) cp9Var;
        switch (b) {
            case 0:
                Status a = cwdVar.a();
                int i = a.a;
                if (i != 0) {
                    ql6 ql6Var = l17Var.a;
                    String str = a.b;
                    Log.w(ql6Var.a, ql6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                l17Var.l = null;
                if (!l17Var.h.isEmpty()) {
                    yj9 yj9Var = l17Var.i;
                    xz3 xz3Var = l17Var.j;
                    yj9Var.removeCallbacks(xz3Var);
                    yj9Var.postDelayed(xz3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = cwdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ql6 ql6Var2 = l17Var.a;
                    String str2 = a2.b;
                    Log.w(ql6Var2.a, ql6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                l17Var.k = null;
                if (!l17Var.h.isEmpty()) {
                    yj9 yj9Var2 = l17Var.i;
                    xz3 xz3Var2 = l17Var.j;
                    yj9Var2.removeCallbacks(xz3Var2);
                    yj9Var2.postDelayed(xz3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
