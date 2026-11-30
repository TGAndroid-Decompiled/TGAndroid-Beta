package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class sb3 implements ni5 {
    public final vb3 a;

    public sb3(vb3 vb3Var) {
        this.a = vb3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, dd ddVar, boolean z) {
        boolean z2;
        boolean g;
        vb3 vb3Var = this.a;
        HashMap hashMap = vb3Var.d;
        if (vb3Var.J == null) {
            th5 th5Var = vb3Var.y;
            if (th5Var != null && th5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ub3 ub3Var = (ub3) hashMap.get(uri);
            ub3Var.getClass();
            pi5 pi5Var = ub3Var.a;
            int size = pi5Var.b.size();
            mcc n = aq5.q(pi5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (vb3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = vb3Var.E.size();
            mp5 listIterator = vb3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                pi5 pi5Var2 = (pi5) listIterator.next();
                if (z2) {
                    g = vb3Var.e(elapsedRealtime, pi5Var2.b());
                } else {
                    g = vb3Var.g(pi5Var2, elapsedRealtime);
                }
                if (g) {
                    i2++;
                }
            }
            kb6 kb6Var = new kb6(z2, size, i, size2, i2);
            vb3Var.c.getClass();
            lb6 u3 = w9f.u3(kb6Var, ddVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    th5 th5Var2 = vb3Var.y;
                    th5Var2.getClass();
                    return th5Var2.a(j);
                }
                ub3 ub3Var2 = (ub3) hashMap.get(uri);
                if (ub3Var2 != null) {
                    return ub3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
