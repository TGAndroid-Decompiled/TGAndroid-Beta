package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class hf3 {
    public static final o60 h = new o60((byte) 2);
    public static final Random i = new Random();
    public k17 d;
    public String f;
    public final cqe a = new cqe();
    public final aqe b = new aqe();
    public final HashMap c = new HashMap();
    public dqe e = dqe.a;
    public long g = -1;

    public final void a(gf3 gf3Var) {
        long j = gf3Var.c;
        if (j != -1 && gf3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(al alVar) {
        k17 k17Var;
        String str = this.f;
        if (str != null) {
            gf3 gf3Var = (gf3) this.c.get(str);
            gf3Var.getClass();
            a(gf3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            gf3 gf3Var2 = (gf3) it.next();
            it.remove();
            if (gf3Var2.e && (k17Var = this.d) != null) {
                k17Var.p(alVar, gf3Var2.a);
            }
        }
    }

    public final defpackage.gf3 c(int r19, defpackage.h77 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf3.c(int, h77):gf3");
    }

    public final synchronized String d(dqe dqeVar, h77 h77Var) {
        return c(dqeVar.g(h77Var.a, this.b).c, h77Var).a;
    }

    public final void e(al alVar) {
        h77 h77Var;
        dqe dqeVar = alVar.b;
        int i2 = alVar.c;
        h77 h77Var2 = alVar.d;
        boolean p = dqeVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                gf3 gf3Var = (gf3) hashMap.get(str);
                gf3Var.getClass();
                a(gf3Var);
                return;
            }
            return;
        }
        gf3 gf3Var2 = (gf3) hashMap.get(str);
        this.f = c(i2, h77Var2).a;
        f(alVar);
        if (h77Var2 != null) {
            long j = h77Var2.d;
            if (h77Var2.c()) {
                if (gf3Var2 == null || gf3Var2.c != j || (h77Var = gf3Var2.d) == null || h77Var.b != h77Var2.b || h77Var.c != h77Var2.c) {
                    c(i2, new h77(j, h77Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.al r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf3.f(al):void");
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
            gf3 gf3Var = (gf3) it.next();
            if (gf3Var.a(alVar)) {
                it.remove();
                boolean equals = gf3Var.a.equals(this.f);
                if (equals) {
                    a(gf3Var);
                }
                if (gf3Var.e) {
                    if (z && equals) {
                        boolean z2 = gf3Var.f;
                    }
                    this.d.p(alVar, gf3Var.a);
                }
            }
        }
        e(alVar);
    }
}
