package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class nif {
    public final byte a;
    public final py6 b;

    public nif(py6 py6Var, byte b) {
        this.a = b;
        this.b = py6Var;
    }

    public final void a(kl9 kl9Var) {
        byte b = this.a;
        py6 py6Var = this.b;
        bqd bqdVar = (bqd) kl9Var;
        switch (b) {
            case 0:
                Status a = bqdVar.a();
                int i = a.a;
                if (i != 0) {
                    zi6 zi6Var = py6Var.a;
                    String str = a.b;
                    Log.w(zi6Var.a, zi6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                py6Var.l = null;
                if (!py6Var.h.isEmpty()) {
                    ag9 ag9Var = py6Var.i;
                    ez3 ez3Var = py6Var.j;
                    ag9Var.removeCallbacks(ez3Var);
                    ag9Var.postDelayed(ez3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = bqdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    zi6 zi6Var2 = py6Var.a;
                    String str2 = a2.b;
                    Log.w(zi6Var2.a, zi6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                py6Var.k = null;
                if (!py6Var.h.isEmpty()) {
                    ag9 ag9Var2 = py6Var.i;
                    ez3 ez3Var2 = py6Var.j;
                    ag9Var2.removeCallbacks(ez3Var2);
                    ag9Var2.postDelayed(ez3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
