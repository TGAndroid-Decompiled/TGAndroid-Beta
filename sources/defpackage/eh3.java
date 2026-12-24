package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class eh3 implements zt5 {
    public final hh3 a;

    public eh3(hh3 hh3Var) {
        this.a = hh3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean c(Uri uri, re reVar, boolean z) {
        boolean z2;
        boolean f;
        hh3 hh3Var = this.a;
        HashMap hashMap = hh3Var.d;
        if (hh3Var.M == null) {
            ft5 ft5Var = hh3Var.y;
            if (ft5Var != null && ft5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            gh3 gh3Var = (gh3) hashMap.get(uri);
            gh3Var.getClass();
            bu5 bu5Var = gh3Var.a;
            int size = bu5Var.b.size();
            fvc n = n16.q(bu5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (hh3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = hh3Var.H.size();
            bw4 listIterator = hh3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                bu5 bu5Var2 = (bu5) listIterator.next();
                if (z2) {
                    f = hh3Var.e(elapsedRealtime, bu5Var2.b());
                } else {
                    f = hh3Var.f(bu5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            on6 on6Var = new on6(z2, size, i, size2, i2);
            hh3Var.c.getClass();
            pn6 d = sye.d(on6Var, reVar);
            if (d != null) {
                long j = d.b;
                if (z2 && d.a == 1) {
                    ft5 ft5Var2 = hh3Var.y;
                    ft5Var2.getClass();
                    return ft5Var2.a(j);
                }
                gh3 gh3Var2 = (gh3) hashMap.get(uri);
                if (gh3Var2 != null) {
                    return gh3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
