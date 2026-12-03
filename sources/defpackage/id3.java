package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class id3 implements il5 {
    public final ld3 a;

    public id3(ld3 ld3Var) {
        this.a = ld3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, ld ldVar, boolean z) {
        boolean z2;
        boolean f;
        ld3 ld3Var = this.a;
        HashMap hashMap = ld3Var.d;
        if (ld3Var.J == null) {
            ok5 ok5Var = ld3Var.y;
            if (ok5Var != null && ok5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            kd3 kd3Var = (kd3) hashMap.get(uri);
            kd3Var.getClass();
            kl5 kl5Var = kd3Var.a;
            int size = kl5Var.b.size();
            ufc n = us5.q(kl5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (ld3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = ld3Var.E.size();
            gs5 listIterator = ld3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                kl5 kl5Var2 = (kl5) listIterator.next();
                if (z2) {
                    f = ld3Var.e(elapsedRealtime, kl5Var2.b());
                } else {
                    f = ld3Var.f(kl5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            fe6 fe6Var = new fe6(z2, size, i, size2, i2);
            ld3Var.c.getClass();
            ge6 u3 = qdf.u3(fe6Var, ldVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    ok5 ok5Var2 = ld3Var.y;
                    ok5Var2.getClass();
                    return ok5Var2.a(j);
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
