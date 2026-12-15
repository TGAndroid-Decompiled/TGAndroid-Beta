package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class fe3 implements vn5 {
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
            bn5 bn5Var = ie3Var.y;
            if (bn5Var != null && bn5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            he3 he3Var = (he3) hashMap.get(uri);
            he3Var.getClass();
            xn5 xn5Var = he3Var.a;
            int size = xn5Var.b.size();
            ujc n = iv5.q(xn5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (ie3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = ie3Var.E.size();
            uu5 listIterator = ie3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                xn5 xn5Var2 = (xn5) listIterator.next();
                if (z2) {
                    f = ie3Var.e(elapsedRealtime, xn5Var2.b());
                } else {
                    f = ie3Var.f(xn5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            wg6 wg6Var = new wg6(z2, size, i, size2, i2);
            ie3Var.c.getClass();
            xg6 u3 = ohf.u3(wg6Var, qdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    bn5 bn5Var2 = ie3Var.y;
                    bn5Var2.getClass();
                    return bn5Var2.a(j);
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
