package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
public final class qef {
    public final byte a;
    public final iw6 b;

    public qef(iw6 iw6Var, byte b) {
        this.a = b;
        this.b = iw6Var;
    }

    public final void a(zh9 zh9Var) {
        byte b = this.a;
        iw6 iw6Var = this.b;
        dmd dmdVar = (dmd) zh9Var;
        switch (b) {
            case 0:
                Status a = dmdVar.a();
                int i = a.a;
                if (i != 0) {
                    rg6 rg6Var = iw6Var.a;
                    String str = a.b;
                    Log.w(rg6Var.a, rg6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                iw6Var.l = null;
                if (!iw6Var.h.isEmpty()) {
                    qc9 qc9Var = iw6Var.i;
                    hx3 hx3Var = iw6Var.j;
                    qc9Var.removeCallbacks(hx3Var);
                    qc9Var.postDelayed(hx3Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = dmdVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    rg6 rg6Var2 = iw6Var.a;
                    String str2 = a2.b;
                    Log.w(rg6Var2.a, rg6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                iw6Var.k = null;
                if (!iw6Var.h.isEmpty()) {
                    qc9 qc9Var2 = iw6Var.i;
                    hx3 hx3Var2 = iw6Var.j;
                    qc9Var2.removeCallbacks(hx3Var2);
                    qc9Var2.postDelayed(hx3Var2, 500L);
                    return;
                }
                return;
        }
    }
}
