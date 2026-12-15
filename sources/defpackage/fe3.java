package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class fe3 implements yn5 {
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
            en5 en5Var = ie3Var.y;
            if (en5Var != null && en5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            he3 he3Var = (he3) hashMap.get(uri);
            he3Var.getClass();
            ao5 ao5Var = he3Var.a;
            int size = ao5Var.b.size();
            dkc n = lv5.q(ao5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (ie3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = ie3Var.E.size();
            xu5 listIterator = ie3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                ao5 ao5Var2 = (ao5) listIterator.next();
                if (z2) {
                    f = ie3Var.e(elapsedRealtime, ao5Var2.b());
                } else {
                    f = ie3Var.f(ao5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            zg6 zg6Var = new zg6(z2, size, i, size2, i2);
            ie3Var.c.getClass();
            ah6 u3 = aif.u3(zg6Var, qdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    en5 en5Var2 = ie3Var.y;
                    en5Var2.getClass();
                    return en5Var2.a(j);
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
