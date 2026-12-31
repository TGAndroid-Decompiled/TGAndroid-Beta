package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class lc3 implements zk5 {
    public final oc3 a;

    public lc3(oc3 oc3Var) {
        this.a = oc3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean c(Uri uri, pe peVar, boolean z) {
        boolean z2;
        boolean f;
        oc3 oc3Var = this.a;
        HashMap hashMap = oc3Var.d;
        if (oc3Var.M == null) {
            fk5 fk5Var = oc3Var.y;
            if (fk5Var != null && fk5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            nc3 nc3Var = (nc3) hashMap.get(uri);
            nc3Var.getClass();
            bl5 bl5Var = nc3Var.a;
            int size = bl5Var.b.size();
            vgf n = hs5.q(bl5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (oc3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = oc3Var.H.size();
            mp4 listIterator = oc3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                bl5 bl5Var2 = (bl5) listIterator.next();
                if (z2) {
                    f = oc3Var.e(elapsedRealtime, bl5Var2.b());
                } else {
                    f = oc3Var.f(bl5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            rd6 rd6Var = new rd6(z2, size, i, size2, i2);
            oc3Var.c.getClass();
            sd6 d = rfi.d(rd6Var, peVar);
            if (d != null) {
                long j = d.b;
                if (z2 && d.a == 1) {
                    fk5 fk5Var2 = oc3Var.y;
                    fk5Var2.getClass();
                    return fk5Var2.a(j);
                }
                nc3 nc3Var2 = (nc3) hashMap.get(uri);
                if (nc3Var2 != null) {
                    return nc3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
