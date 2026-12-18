package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class ag3 implements ss5 {
    public final dg3 a;

    public ag3(dg3 dg3Var) {
        this.a = dg3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, rd rdVar, boolean z) {
        boolean z2;
        boolean f;
        dg3 dg3Var = this.a;
        HashMap hashMap = dg3Var.d;
        if (dg3Var.M == null) {
            yr5 yr5Var = dg3Var.y;
            if (yr5Var != null && yr5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            cg3 cg3Var = (cg3) hashMap.get(uri);
            cg3Var.getClass();
            us5 us5Var = cg3Var.a;
            int size = us5Var.b.size();
            xsc n = g06.q(us5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (dg3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = dg3Var.H.size();
            xu4 listIterator = dg3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                us5 us5Var2 = (us5) listIterator.next();
                if (z2) {
                    f = dg3Var.e(elapsedRealtime, us5Var2.b());
                } else {
                    f = dg3Var.f(us5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            fm6 fm6Var = new fm6(z2, size, i, size2, i2);
            dg3Var.c.getClass();
            gm6 e = ewe.e(fm6Var, rdVar);
            if (e != null) {
                long j = e.b;
                if (z2 && e.a == 1) {
                    yr5 yr5Var2 = dg3Var.y;
                    yr5Var2.getClass();
                    return yr5Var2.a(j);
                }
                cg3 cg3Var2 = (cg3) hashMap.get(uri);
                if (cg3Var2 != null) {
                    return cg3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
