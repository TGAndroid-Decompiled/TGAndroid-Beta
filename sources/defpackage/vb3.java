package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class vb3 implements rj5 {
    public final yb3 a;

    public vb3(yb3 yb3Var) {
        this.a = yb3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean b(Uri uri, ed edVar, boolean z) {
        boolean z2;
        boolean f;
        yb3 yb3Var = this.a;
        HashMap hashMap = yb3Var.d;
        if (yb3Var.J == null) {
            xi5 xi5Var = yb3Var.y;
            if (xi5Var != null && xi5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            xb3 xb3Var = (xb3) hashMap.get(uri);
            xb3Var.getClass();
            tj5 tj5Var = xb3Var.a;
            int size = tj5Var.b.size();
            tdc n = er5.q(tj5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (yb3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = yb3Var.E.size();
            qq5 listIterator = yb3Var.E.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                tj5 tj5Var2 = (tj5) listIterator.next();
                if (z2) {
                    f = yb3Var.e(elapsedRealtime, tj5Var2.b());
                } else {
                    f = yb3Var.f(tj5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            oc6 oc6Var = new oc6(z2, size, i, size2, i2);
            yb3Var.c.getClass();
            pc6 u3 = obf.u3(oc6Var, edVar);
            if (u3 != null) {
                long j = u3.b;
                if (z2 && u3.a == 1) {
                    xi5 xi5Var2 = yb3Var.y;
                    xi5Var2.getClass();
                    return xi5Var2.a(j);
                }
                xb3 xb3Var2 = (xb3) hashMap.get(uri);
                if (xb3Var2 != null) {
                    return xb3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
