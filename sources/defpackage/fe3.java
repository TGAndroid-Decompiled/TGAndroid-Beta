package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class fe3 implements ao5 {
    public final ie3 a;

    public fe3(ie3 ie3Var) {
        this.a = ie3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, qd qdVar, boolean z) {
        boolean z2;
        boolean f;
        ie3 ie3Var = this.a;
        HashMap hashMap = ie3Var.d;
        if (ie3Var.J == null) {
            gn5 gn5Var = ie3Var.y;
            if (gn5Var != null && gn5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            he3 he3Var = (he3) hashMap.get(uri);
            he3Var.getClass();
            co5 co5Var = he3Var.a;
            int size = co5Var.b.size();
            fkc n = nv5.q(co5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (ie3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = ie3Var.E.size();
            zu5 listIterator = ie3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                co5 co5Var2 = (co5) listIterator.next();
                if (z2) {
                    f = ie3Var.e(elapsedRealtime, co5Var2.b());
                } else {
                    f = ie3Var.f(co5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            bh6 bh6Var = new bh6(z2, size, i, size2, i2);
            ie3Var.c.getClass();
            ch6 u3 = cif.u3(bh6Var, qdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    gn5 gn5Var2 = ie3Var.y;
                    gn5Var2.getClass();
                    return gn5Var2.a(j);
                }
                he3 he3Var2 = (he3) hashMap.get(uri);
                if (he3Var2 != null) {
                    return he3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
