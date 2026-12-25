package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class ch3 implements vt5 {
    public final fh3 a;

    public ch3(fh3 fh3Var) {
        this.a = fh3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean c(Uri uri, re reVar, boolean z) {
        boolean z2;
        boolean f;
        fh3 fh3Var = this.a;
        HashMap hashMap = fh3Var.d;
        if (fh3Var.M == null) {
            bt5 bt5Var = fh3Var.y;
            if (bt5Var != null && bt5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            eh3 eh3Var = (eh3) hashMap.get(uri);
            eh3Var.getClass();
            xt5 xt5Var = eh3Var.a;
            int size = xt5Var.b.size();
            wtc n = j16.q(xt5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (fh3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = fh3Var.H.size();
            zv4 listIterator = fh3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                xt5 xt5Var2 = (xt5) listIterator.next();
                if (z2) {
                    f = fh3Var.e(elapsedRealtime, xt5Var2.b());
                } else {
                    f = fh3Var.f(xt5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            ln6 ln6Var = new ln6(z2, size, i, size2, i2);
            fh3Var.c.getClass();
            mn6 e = jxe.e(ln6Var, reVar);
            if (e != null) {
                long j = e.b;
                if (z2 && e.a == 1) {
                    bt5 bt5Var2 = fh3Var.y;
                    bt5Var2.getClass();
                    return bt5Var2.a(j);
                }
                eh3 eh3Var2 = (eh3) hashMap.get(uri);
                if (eh3Var2 != null) {
                    return eh3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
