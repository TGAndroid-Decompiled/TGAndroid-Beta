package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class clf {
    public final byte a;
    public final h07 b;

    public clf(h07 h07Var, byte b) {
        this.a = b;
        this.b = h07Var;
    }

    public final void a(en9 en9Var) {
        byte b = this.a;
        h07 h07Var = this.b;
        rsd rsdVar = (rsd) en9Var;
        switch (b) {
            case 0:
                Status a = rsdVar.a();
                int i = a.a;
                if (i != 0) {
                    cl6 cl6Var = h07Var.a;
                    String str = a.b;
                    Log.w(cl6Var.a, cl6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                h07Var.l = null;
                if (!h07Var.h.isEmpty()) {
                    bi9 bi9Var = h07Var.i;
                    xz3 xz3Var = h07Var.j;
                    bi9Var.removeCallbacks(xz3Var);
                    bi9Var.postDelayed(xz3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = rsdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    cl6 cl6Var2 = h07Var.a;
                    String str2 = a2.b;
                    Log.w(cl6Var2.a, cl6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                h07Var.k = null;
                if (!h07Var.h.isEmpty()) {
                    bi9 bi9Var2 = h07Var.i;
                    xz3 xz3Var2 = h07Var.j;
                    bi9Var2.removeCallbacks(xz3Var2);
                    bi9Var2.postDelayed(xz3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
