package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class od3 implements xl5 {
    public final rd3 a;

    public od3(rd3 rd3Var) {
        this.a = rd3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, rd rdVar, boolean z) {
        boolean z2;
        boolean f;
        rd3 rd3Var = this.a;
        HashMap hashMap = rd3Var.d;
        if (rd3Var.J == null) {
            dl5 dl5Var = rd3Var.y;
            if (dl5Var != null && dl5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            qd3 qd3Var = (qd3) hashMap.get(uri);
            qd3Var.getClass();
            zl5 zl5Var = qd3Var.a;
            int size = zl5Var.b.size();
            rhc n = kt5.q(zl5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (rd3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = rd3Var.E.size();
            ws5 listIterator = rd3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                zl5 zl5Var2 = (zl5) listIterator.next();
                if (z2) {
                    f = rd3Var.e(elapsedRealtime, zl5Var2.b());
                } else {
                    f = rd3Var.f(zl5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            we6 we6Var = new we6(z2, size, i, size2, i2);
            rd3Var.c.getClass();
            xe6 t3 = lff.t3(we6Var, rdVar);
            if (t3 != null) {
                long j = t3.b;
                if (z2 && t3.a == 1) {
                    dl5 dl5Var2 = rd3Var.y;
                    dl5Var2.getClass();
                    return dl5Var2.a(j);
                }
                qd3 qd3Var2 = (qd3) hashMap.get(uri);
                if (qd3Var2 != null) {
                    return qd3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
