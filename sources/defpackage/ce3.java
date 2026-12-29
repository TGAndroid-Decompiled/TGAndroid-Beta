package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
public final class ce3 implements do5 {
    public final fe3 a;

    public ce3(fe3 fe3Var) {
        this.a = fe3Var;
    }

    @Override
    public final void a() {
        this.a.e.remove(this);
    }

    @Override
    public final boolean c(Uri uri, ne neVar, boolean z) {
        boolean z2;
        boolean f;
        fe3 fe3Var = this.a;
        HashMap hashMap = fe3Var.d;
        if (fe3Var.M == null) {
            jn5 jn5Var = fe3Var.y;
            if (jn5Var != null && jn5Var.k) {
                z2 = true;
            } else {
                z2 = false;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            ee3 ee3Var = (ee3) hashMap.get(uri);
            ee3Var.getClass();
            fo5 fo5Var = ee3Var.a;
            int size = fo5Var.b.size();
            s8f n = rv5.q(fo5Var.b.values()).n();
            int i = 0;
            while (n.hasNext()) {
                if (fe3Var.e(elapsedRealtime, (Uri) n.next())) {
                    i++;
                }
            }
            int size2 = fe3Var.H.size();
            yr4 listIterator = fe3Var.H.listIterator(0);
            int i2 = 0;
            while (listIterator.hasNext()) {
                fo5 fo5Var2 = (fo5) listIterator.next();
                if (z2) {
                    f = fe3Var.e(elapsedRealtime, fo5Var2.b());
                } else {
                    f = fe3Var.f(fo5Var2, elapsedRealtime);
                }
                if (f) {
                    i2++;
                }
            }
            fh6 fh6Var = new fh6(z2, size, i, size2, i2);
            fe3Var.c.getClass();
            gh6 e = d8i.e(fh6Var, neVar);
            if (e != null) {
                long j = e.b;
                if (z2 && e.a == 1) {
                    jn5 jn5Var2 = fe3Var.y;
                    jn5Var2.getClass();
                    return jn5Var2.a(j);
                }
                ee3 ee3Var2 = (ee3) hashMap.get(uri);
                if (ee3Var2 != null) {
                    return ee3Var2.a(j, uri, null);
                }
            }
        }
        return false;
    }
}
