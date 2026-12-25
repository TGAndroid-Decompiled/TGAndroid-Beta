package defpackage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayDeque;
public final class pwf {
    public final byte a;
    public final q57 b;

    public pwf(q57 q57Var, byte b) {
        this.a = b;
        this.b = q57Var;
    }

    public final void a(vu9 vu9Var) {
        byte b = this.a;
        q57 q57Var = this.b;
        f4e f4eVar = (f4e) vu9Var;
        switch (b) {
            case 0:
                Status a = f4eVar.a();
                int i = a.a;
                if (i != 0) {
                    pr6 pr6Var = (pr6) q57Var.b;
                    String str = a.b;
                    Log.w(pr6Var.a, pr6Var.d("Error fetching queue item ids, statusCode=" + i + ", statusMessage=" + str, new Object[0]));
                }
                q57Var.l = null;
                if (!((ArrayDeque) q57Var.h).isEmpty()) {
                    rp9 rp9Var = (rp9) q57Var.i;
                    x34 x34Var = (x34) q57Var.j;
                    rp9Var.removeCallbacks(x34Var);
                    rp9Var.postDelayed(x34Var, 500L);
                    return;
                }
                return;
            default:
                Status a2 = f4eVar.a();
                int i2 = a2.a;
                if (i2 != 0) {
                    pr6 pr6Var2 = (pr6) q57Var.b;
                    String str2 = a2.b;
                    Log.w(pr6Var2.a, pr6Var2.d("Error fetching queue items, statusCode=" + i2 + ", statusMessage=" + str2, new Object[0]));
                }
                q57Var.k = null;
                if (!((ArrayDeque) q57Var.h).isEmpty()) {
                    rp9 rp9Var2 = (rp9) q57Var.i;
                    x34 x34Var2 = (x34) q57Var.j;
                    rp9Var2.removeCallbacks(x34Var2);
                    rp9Var2.postDelayed(x34Var2, 500L);
                    return;
                }
                return;
        }
    }
}
