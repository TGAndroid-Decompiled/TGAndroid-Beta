package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class hif {
    public final byte a;
    public final ky6 b;

    public hif(ky6 ky6Var, byte b) {
        this.a = b;
        this.b = ky6Var;
    }

    public final void a(zk9 zk9Var) {
        byte b = this.a;
        ky6 ky6Var = this.b;
        xpd xpdVar = (xpd) zk9Var;
        switch (b) {
            case 0:
                Status a = xpdVar.a();
                int i = a.a;
                if (i != 0) {
                    ui6 ui6Var = ky6Var.a;
                    String str = a.b;
                    Log.w(ui6Var.a, ui6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                ky6Var.l = null;
                if (!ky6Var.h.isEmpty()) {
                    qf9 qf9Var = ky6Var.i;
                    az3 az3Var = ky6Var.j;
                    qf9Var.removeCallbacks(az3Var);
                    qf9Var.postDelayed(az3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = xpdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    ui6 ui6Var2 = ky6Var.a;
                    String str2 = a2.b;
                    Log.w(ui6Var2.a, ui6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                ky6Var.k = null;
                if (!ky6Var.h.isEmpty()) {
                    qf9 qf9Var2 = ky6Var.i;
                    az3 az3Var2 = ky6Var.j;
                    qf9Var2.removeCallbacks(az3Var2);
                    qf9Var2.postDelayed(az3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
