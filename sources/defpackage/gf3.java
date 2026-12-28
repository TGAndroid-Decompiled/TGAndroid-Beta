package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class gf3 {
    public static final o60 h = new o60((byte) 2);
    public static final Random i = new Random();
    public d07 d;
    public String f;
    public final bne a = new bne();
    public final zme b = new zme();
    public final HashMap c = new HashMap();
    public cne e = cne.a;
    public long g = -1;

    public final void a(ff3 ff3Var) {
        long j = ff3Var.c;
        if (j != -1 && ff3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(al alVar) {
        d07 d07Var;
        String str = this.f;
        if (str != null) {
            ff3 ff3Var = (ff3) this.c.get(str);
            ff3Var.getClass();
            a(ff3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ff3 ff3Var2 = (ff3) it.next();
            it.remove();
            if (ff3Var2.e && (d07Var = this.d) != null) {
                d07Var.p(alVar, ff3Var2.a);
            }
        }
    }

    public final defpackage.ff3 c(int r19, defpackage.a67 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf3.c(int, a67):ff3");
    }

    public final synchronized String d(cne cneVar, a67 a67Var) {
        return c(cneVar.g(a67Var.a, this.b).c, a67Var).a;
    }

    public final void e(al alVar) {
        a67 a67Var;
        cne cneVar = alVar.b;
        int i2 = alVar.c;
        a67 a67Var2 = alVar.d;
        boolean p = cneVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ff3 ff3Var = (ff3) hashMap.get(str);
                ff3Var.getClass();
                a(ff3Var);
                return;
            }
            return;
        }
        ff3 ff3Var2 = (ff3) hashMap.get(str);
        this.f = c(i2, a67Var2).a;
        f(alVar);
        if (a67Var2 != null) {
            long j = a67Var2.d;
            if (a67Var2.c()) {
                if (ff3Var2 == null || ff3Var2.c != j || (a67Var = ff3Var2.d) == null || a67Var.b != a67Var2.b || a67Var.c != a67Var2.c) {
                    c(i2, new a67(j, a67Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.al r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gf3.f(al):void");
    }

    public final synchronized void g(al alVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ff3 ff3Var = (ff3) it.next();
            if (ff3Var.a(alVar)) {
                it.remove();
                boolean equals = ff3Var.a.equals(this.f);
                if (equals) {
                    a(ff3Var);
                }
                if (ff3Var.e) {
                    if (z && equals) {
                        boolean z2 = ff3Var.f;
                    }
                    this.d.p(alVar, ff3Var.a);
                }
            }
        }
        e(alVar);
    }
}
