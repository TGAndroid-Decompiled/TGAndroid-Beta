package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class jd3 implements kl5 {
    public final md3 a;

    public jd3(md3 md3Var) {
        this.a = md3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, md mdVar, boolean z) {
        boolean z2;
        boolean f;
        md3 md3Var = this.a;
        HashMap hashMap = md3Var.d;
        if (md3Var.J == null) {
            qk5 qk5Var = md3Var.y;
            if (qk5Var != null && qk5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ld3 ld3Var = (ld3) hashMap.get(uri);
            ld3Var.getClass();
            ml5 ml5Var = ld3Var.a;
            int size = ml5Var.b.size();
            vfc n = ws5.q(ml5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (md3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = md3Var.E.size();
            is5 listIterator = md3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                ml5 ml5Var2 = (ml5) listIterator.next();
                if (z2) {
                    f = md3Var.e(elapsedRealtime, ml5Var2.b());
                } else {
                    f = md3Var.f(ml5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            he6 he6Var = new he6(z2, size, i, size2, i2);
            md3Var.c.getClass();
            ie6 u3 = qdf.u3(he6Var, mdVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    qk5 qk5Var2 = md3Var.y;
                    qk5Var2.getClass();
                    return qk5Var2.a(j);
                }
                ld3 ld3Var2 = (ld3) hashMap.get(uri);
                if (ld3Var2 != null) {
                    return ld3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
