package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class pc3 implements ok5 {
    public final sc3 a;

    public pc3(sc3 sc3Var) {
        this.a = sc3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        boolean z2;
        boolean f;
        sc3 sc3Var = this.a;
        HashMap hashMap = sc3Var.d;
        if (sc3Var.J == null) {
            uj5 uj5Var = sc3Var.y;
            if (uj5Var != null && uj5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            rc3 rc3Var = (rc3) hashMap.get(uri);
            rc3Var.getClass();
            qk5 qk5Var = rc3Var.a;
            int size = qk5Var.b.size();
            vec n = as5.q(qk5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (sc3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = sc3Var.E.size();
            mr5 listIterator = sc3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                qk5 qk5Var2 = (qk5) listIterator.next();
                if (z2) {
                    f = sc3Var.e(elapsedRealtime, qk5Var2.b());
                } else {
                    f = sc3Var.f(qk5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            ld6 ld6Var = new ld6(z2, size, i, size2, i2);
            sc3Var.c.getClass();
            md6 u3 = ncf.u3(ld6Var, ddVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    uj5 uj5Var2 = sc3Var.y;
                    uj5Var2.getClass();
                    return uj5Var2.a(j);
                }
                rc3 rc3Var2 = (rc3) hashMap.get(uri);
                if (rc3Var2 != null) {
                    return rc3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
