package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class ff3 {
    public static final u50 h = new u50((byte) 2);
    public static final Random i = new Random();
    public f17 d;
    public String f;
    public final x4c a = new x4c();
    public final v4c b = new v4c();
    public final HashMap c = new HashMap();
    public y4c e = y4c.a;
    public long g = -1;

    public final void a(ef3 ef3Var) {
        long j = ef3Var.c;
        if (j != -1 && ef3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ok okVar) {
        f17 f17Var;
        String str = this.f;
        if (str != null) {
            ef3 ef3Var = (ef3) this.c.get(str);
            ef3Var.getClass();
            a(ef3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ef3 ef3Var2 = (ef3) it.next();
            it.remove();
            if (ef3Var2.e && (f17Var = this.d) != null) {
                f17Var.p(okVar, ef3Var2.a);
            }
        }
    }

    public final defpackage.ef3 c(int r19, defpackage.f77 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff3.c(int, f77):ef3");
    }

    public final synchronized String d(y4c y4cVar, f77 f77Var) {
        return c(y4cVar.g(f77Var.a, this.b).c, f77Var).a;
    }

    public final void e(ok okVar) {
        f77 f77Var;
        y4c y4cVar = okVar.b;
        int i2 = okVar.c;
        f77 f77Var2 = okVar.d;
        boolean p = y4cVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ef3 ef3Var = (ef3) hashMap.get(str);
                ef3Var.getClass();
                a(ef3Var);
                return;
            }
            return;
        }
        ef3 ef3Var2 = (ef3) hashMap.get(str);
        this.f = c(i2, f77Var2).a;
        f(okVar);
        if (f77Var2 != null) {
            long j = f77Var2.d;
            if (f77Var2.c()) {
                if (ef3Var2 == null || ef3Var2.c != j || (f77Var = ef3Var2.d) == null || f77Var.b != f77Var2.b || f77Var.c != f77Var2.c) {
                    c(i2, new f77(j, f77Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.ok r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ff3.f(ok):void");
    }

    public final synchronized void g(ok okVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ef3 ef3Var = (ef3) it.next();
            if (ef3Var.a(okVar)) {
                it.remove();
                boolean equals = ef3Var.a.equals(this.f);
                if (equals) {
                    a(ef3Var);
                }
                if (ef3Var.e) {
                    if (z && equals) {
                        boolean z2 = ef3Var.f;
                    }
                    this.d.p(okVar, ef3Var.a);
                }
            }
        }
        e(okVar);
    }
}
