package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class id3 implements rl5 {
    public final ld3 a;

    public id3(ld3 ld3Var) {
        this.a = ld3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, md mdVar, boolean z) {
        boolean z2;
        boolean f;
        ld3 ld3Var = this.a;
        HashMap hashMap = ld3Var.d;
        if (ld3Var.J == null) {
            xk5 xk5Var = ld3Var.y;
            if (xk5Var != null && xk5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            kd3 kd3Var = (kd3) hashMap.get(uri);
            kd3Var.getClass();
            tl5 tl5Var = kd3Var.a;
            int size = tl5Var.b.size();
            khc n = dt5.q(tl5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (ld3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = ld3Var.E.size();
            ps5 listIterator = ld3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                tl5 tl5Var2 = (tl5) listIterator.next();
                if (z2) {
                    f = ld3Var.e(elapsedRealtime, tl5Var2.b());
                } else {
                    f = ld3Var.f(tl5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            re6 re6Var = new re6(z2, size, i, size2, i2);
            ld3Var.c.getClass();
            se6 u3 = fff.u3(re6Var, mdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    xk5 xk5Var2 = ld3Var.y;
                    xk5Var2.getClass();
                    return xk5Var2.a(j);
                }
                kd3 kd3Var2 = (kd3) hashMap.get(uri);
                if (kd3Var2 != null) {
                    return kd3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
