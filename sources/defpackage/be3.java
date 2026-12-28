package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class be3 implements bo5 {
    public final ee3 a;

    public be3(ee3 ee3Var) {
        this.a = ee3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean c(Uri uri, ne neVar, boolean z) {
        boolean z2;
        boolean f;
        ee3 ee3Var = this.a;
        HashMap hashMap = ee3Var.d;
        if (ee3Var.M == null) {
            hn5 hn5Var = ee3Var.y;
            if (hn5Var != null && hn5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            de3 de3Var = (de3) hashMap.get(uri);
            de3Var.getClass();
            do5 do5Var = de3Var.a;
            int size = do5Var.b.size();
            b5f n = pv5.q(do5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (ee3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = ee3Var.H.size();
            xr4 listIterator = ee3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                do5 do5Var2 = (do5) listIterator.next();
                if (z2) {
                    f = ee3Var.e(elapsedRealtime, do5Var2.b());
                } else {
                    f = ee3Var.f(do5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            bh6 bh6Var = new bh6(z2, size, i, size2, i2);
            ee3Var.c.getClass();
            ch6 e = k4i.e(bh6Var, neVar);
            if (e != null) {
                long j = e.b;
                if (z2 && e.a == 1) {
                    hn5 hn5Var2 = ee3Var.y;
                    hn5Var2.getClass();
                    return hn5Var2.a(j);
                }
                de3 de3Var2 = (de3) hashMap.get(uri);
                if (de3Var2 != null) {
                    return de3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
