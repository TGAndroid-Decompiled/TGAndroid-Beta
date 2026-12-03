package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class sgf {
    public final byte a;
    public final zx6 b;

    public sgf(zx6 zx6Var, byte b) {
        this.a = b;
        this.b = zx6Var;
    }

    public final void a(tj9 tj9Var) {
        byte b = this.a;
        zx6 zx6Var = this.b;
        hod hodVar = (hod) tj9Var;
        switch (b) {
            case 0:
                Status a = hodVar.a();
                int i = a.a;
                if (i != 0) {
                    ki6 ki6Var = zx6Var.a;
                    String str = a.b;
                    Log.w(ki6Var.a, ki6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                zx6Var.l = null;
                if (!zx6Var.h.isEmpty()) {
                    le9 le9Var = zx6Var.i;
                    zy3 zy3Var = zx6Var.j;
                    le9Var.removeCallbacks(zy3Var);
                    le9Var.postDelayed(zy3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = hodVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ki6 ki6Var2 = zx6Var.a;
                    String str2 = a2.b;
                    Log.w(ki6Var2.a, ki6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                zx6Var.k = null;
                if (!zx6Var.h.isEmpty()) {
                    le9 le9Var2 = zx6Var.i;
                    zy3 zy3Var2 = zx6Var.j;
                    le9Var2.removeCallbacks(zy3Var2);
                    le9Var2.postDelayed(zy3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
