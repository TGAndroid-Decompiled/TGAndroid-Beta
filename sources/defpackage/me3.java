package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class me3 {
    public static final j50 h = new j50((byte) 2);
    public static final Random i = new Random();
    public ey6 d;
    public String f;
    public final mzb a = new mzb();
    public final kzb b = new kzb();
    public final HashMap c = new HashMap();
    public nzb e = nzb.a;
    public long g = -1;

    public final void a(le3 le3Var) {
        long j = le3Var.c;
        if (j != -1 && le3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ck ckVar) {
        ey6 ey6Var;
        String str = this.f;
        if (str != null) {
            le3 le3Var = (le3) this.c.get(str);
            le3Var.getClass();
            a(le3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            le3 le3Var2 = (le3) it.next();
            it.remove();
            if (le3Var2.e && (ey6Var = this.d) != null) {
                ey6Var.p(ckVar, le3Var2.a);
            }
        }
    }

    public final defpackage.le3 c(int r19, defpackage.d47 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me3.c(int, d47):le3");
    }

    public final synchronized String d(nzb nzbVar, d47 d47Var) {
        return c(nzbVar.g(d47Var.a, this.b).c, d47Var).a;
    }

    public final void e(ck ckVar) {
        d47 d47Var;
        nzb nzbVar = ckVar.b;
        int i2 = ckVar.c;
        d47 d47Var2 = ckVar.d;
        boolean p = nzbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                le3 le3Var = (le3) hashMap.get(str);
                le3Var.getClass();
                a(le3Var);
                return;
            }
            return;
        }
        le3 le3Var2 = (le3) hashMap.get(str);
        this.f = c(i2, d47Var2).a;
        f(ckVar);
        if (d47Var2 != null) {
            long j = d47Var2.d;
            if (d47Var2.c()) {
                if (le3Var2 == null || le3Var2.c != j || (d47Var = le3Var2.d) == null || d47Var.b != d47Var2.b || d47Var.c != d47Var2.c) {
                    c(i2, new d47(j, d47Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.ck r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me3.f(ck):void");
    }

    public final synchronized void g(ck ckVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            le3 le3Var = (le3) it.next();
            if (le3Var.a(ckVar)) {
                it.remove();
                boolean equals = le3Var.a.equals(this.f);
                if (equals) {
                    a(le3Var);
                }
                if (le3Var.e) {
                    if (z && equals) {
                        boolean z2 = le3Var.f;
                    }
                    this.d.p(ckVar, le3Var.a);
                }
            }
        }
        e(ckVar);
    }
}
