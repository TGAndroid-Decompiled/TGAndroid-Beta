package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class me3 {
    public static final i50 h = new i50((byte) 2);
    public static final Random i = new Random();
    public sx6 d;
    public String f;
    public final wxb a = new wxb();
    public final uxb b = new uxb();
    public final HashMap c = new HashMap();
    public xxb e = xxb.a;
    public long g = -1;

    public final void a(le3 le3Var) {
        long j = le3Var.c;
        if (j != -1 && le3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(bk bkVar) {
        sx6 sx6Var;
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
            if (le3Var2.e && (sx6Var = this.d) != null) {
                sx6Var.p(bkVar, le3Var2.a);
            }
        }
    }

    public final defpackage.le3 c(int r19, defpackage.s37 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me3.c(int, s37):le3");
    }

    public final synchronized String d(xxb xxbVar, s37 s37Var) {
        return c(xxbVar.g(s37Var.a, this.b).c, s37Var).a;
    }

    public final void e(bk bkVar) {
        s37 s37Var;
        xxb xxbVar = bkVar.b;
        int i2 = bkVar.c;
        s37 s37Var2 = bkVar.d;
        boolean p = xxbVar.p();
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
        this.f = c(i2, s37Var2).a;
        f(bkVar);
        if (s37Var2 != null) {
            long j = s37Var2.d;
            if (s37Var2.c()) {
                if (le3Var2 == null || le3Var2.c != j || (s37Var = le3Var2.d) == null || s37Var.b != s37Var2.b || s37Var.c != s37Var2.c) {
                    c(i2, new s37(j, s37Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.bk r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me3.f(bk):void");
    }

    public final synchronized void g(bk bkVar, int i2) {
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
            if (le3Var.a(bkVar)) {
                it.remove();
                boolean equals = le3Var.a.equals(this.f);
                if (equals) {
                    a(le3Var);
                }
                if (le3Var.e) {
                    if (z && equals) {
                        boolean z2 = le3Var.f;
                    }
                    this.d.p(bkVar, le3Var.a);
                }
            }
        }
        e(bkVar);
    }
}
