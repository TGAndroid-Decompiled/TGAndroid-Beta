package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;
public final class fbi {
    public final byte a;
    public final h07 b;

    public fbi(h07 h07Var, byte b) {
        this.a = b;
        this.b = h07Var;
    }

    public final void a(do9 do9Var) {
        byte b = this.a;
        h07 h07Var = this.b;
        vig vigVar = (vig) do9Var;
        switch (b) {
            case 0:
                Status a = vigVar.a();
                int i = a.a;
                if (i != 0) {
                    zl6 zl6Var = (zl6) h07Var.b;
                    String str = a.b;
                    Log.w(zl6Var.a, zl6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                h07Var.l = null;
                if (!((ArrayDeque) h07Var.h).isEmpty()) {
                    yi9 yi9Var = (yi9) h07Var.i;
                    s04 s04Var = (s04) h07Var.j;
                    yi9Var.removeCallbacks(s04Var);
                    yi9Var.postDelayed(s04Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = vigVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    zl6 zl6Var2 = (zl6) h07Var.b;
                    String str2 = a2.b;
                    Log.w(zl6Var2.a, zl6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                h07Var.k = null;
                if (!((ArrayDeque) h07Var.h).isEmpty()) {
                    yi9 yi9Var2 = (yi9) h07Var.i;
                    s04 s04Var2 = (s04) h07Var.j;
                    yi9Var2.removeCallbacks(s04Var2);
                    yi9Var2.postDelayed(s04Var2, 500L);
                    return;
                }
                return;
        }
    }
}
