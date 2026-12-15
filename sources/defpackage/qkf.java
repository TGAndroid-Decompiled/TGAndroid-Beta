package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class qkf {
    public final byte a;
    public final d07 b;

    public qkf(d07 d07Var, byte b) {
        this.a = b;
        this.b = d07Var;
    }

    public final void a(an9 an9Var) {
        byte b = this.a;
        d07 d07Var = this.b;
        fsd fsdVar = (fsd) an9Var;
        switch (b) {
            case 0:
                Status a = fsdVar.a();
                int i = a.a;
                if (i != 0) {
                    zk6 zk6Var = d07Var.a;
                    String str = a.b;
                    Log.w(zk6Var.a, zk6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                d07Var.l = null;
                if (!d07Var.h.isEmpty()) {
                    xh9 xh9Var = d07Var.i;
                    uz3 uz3Var = d07Var.j;
                    xh9Var.removeCallbacks(uz3Var);
                    xh9Var.postDelayed(uz3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = fsdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    zk6 zk6Var2 = d07Var.a;
                    String str2 = a2.b;
                    Log.w(zk6Var2.a, zk6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                d07Var.k = null;
                if (!d07Var.h.isEmpty()) {
                    xh9 xh9Var2 = d07Var.i;
                    uz3 uz3Var2 = d07Var.j;
                    xh9Var2.removeCallbacks(uz3Var2);
                    xh9Var2.postDelayed(uz3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
