package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class rd3 implements an5 {
    public final ud3 a;

    public rd3(ud3 ud3Var) {
        this.a = ud3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, pd pdVar, boolean z) {
        boolean z2;
        boolean f;
        ud3 ud3Var = this.a;
        HashMap hashMap = ud3Var.d;
        if (ud3Var.J == null) {
            gm5 gm5Var = ud3Var.y;
            if (gm5Var != null && gm5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            td3 td3Var = (td3) hashMap.get(uri);
            td3Var.getClass();
            cn5 cn5Var = td3Var.a;
            int size = cn5Var.b.size();
            bic n = nu5.q(cn5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (ud3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = ud3Var.E.size();
            zt5 listIterator = ud3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                cn5 cn5Var2 = (cn5) listIterator.next();
                if (z2) {
                    f = ud3Var.e(elapsedRealtime, cn5Var2.b());
                } else {
                    f = ud3Var.f(cn5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            ag6 ag6Var = new ag6(z2, size, i, size2, i2);
            ud3Var.c.getClass();
            bg6 u3 = wff.u3(ag6Var, pdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    gm5 gm5Var2 = ud3Var.y;
                    gm5Var2.getClass();
                    return gm5Var2.a(j);
                }
                td3 td3Var2 = (td3) hashMap.get(uri);
                if (td3Var2 != null) {
                    return td3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
