package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class rc3 implements ij5 {
    public final uc3 a;

    public rc3(uc3 uc3Var) {
        this.a = uc3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, ee eeVar, boolean z) {
        boolean z2;
        boolean f;
        uc3 uc3Var = this.a;
        HashMap hashMap = uc3Var.d;
        if (uc3Var.J == null) {
            oi5 oi5Var = uc3Var.y;
            if (oi5Var != null && oi5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            tc3 tc3Var = (tc3) hashMap.get(uri);
            tc3Var.getClass();
            kj5 kj5Var = tc3Var.a;
            int size = kj5Var.b.size();
            xcc n = wq5.q(kj5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (uc3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = uc3Var.E.size();
            iq5 listIterator = uc3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                kj5 kj5Var2 = (kj5) listIterator.next();
                if (z2) {
                    f = uc3Var.e(elapsedRealtime, kj5Var2.b());
                } else {
                    f = uc3Var.f(kj5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            fc6 fc6Var = new fc6(z2, size, i, size2, i2);
            uc3Var.c.getClass();
            gc6 u3 = iaf.u3(fc6Var, eeVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    oi5 oi5Var2 = uc3Var.y;
                    oi5Var2.getClass();
                    return oi5Var2.a(j);
                }
                tc3 tc3Var2 = (tc3) hashMap.get(uri);
                if (tc3Var2 != null) {
                    return tc3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
