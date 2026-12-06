package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class se3 {
    public static final o50 h = new o50((byte) 2);
    public static final Random i = new Random();
    public jy6 d;
    public String f;
    public final tzb a = new tzb();
    public final rzb b = new rzb();
    public final HashMap c = new HashMap();
    public uzb e = uzb.a;
    public long g = -1;

    public final void a(re3 re3Var) {
        long j = re3Var.c;
        if (j != -1 && re3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ik ikVar) {
        jy6 jy6Var;
        String str = this.f;
        if (str != null) {
            re3 re3Var = (re3) this.c.get(str);
            re3Var.getClass();
            a(re3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            re3 re3Var2 = (re3) it.next();
            it.remove();
            if (re3Var2.e && (jy6Var = this.d) != null) {
                jy6Var.p(ikVar, re3Var2.a);
            }
        }
    }

    public final defpackage.re3 c(int r19, defpackage.j47 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se3.c(int, j47):re3");
    }

    public final synchronized String d(uzb uzbVar, j47 j47Var) {
        return c(uzbVar.g(j47Var.a, this.b).c, j47Var).a;
    }

    public final void e(ik ikVar) {
        j47 j47Var;
        uzb uzbVar = ikVar.b;
        int i2 = ikVar.c;
        j47 j47Var2 = ikVar.d;
        boolean p = uzbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                re3 re3Var = (re3) hashMap.get(str);
                re3Var.getClass();
                a(re3Var);
                return;
            }
            return;
        }
        re3 re3Var2 = (re3) hashMap.get(str);
        this.f = c(i2, j47Var2).a;
        f(ikVar);
        if (j47Var2 != null) {
            long j = j47Var2.d;
            if (j47Var2.c()) {
                if (re3Var2 == null || re3Var2.c != j || (j47Var = re3Var2.d) == null || j47Var.b != j47Var2.b || j47Var.c != j47Var2.c) {
                    c(i2, new j47(j, j47Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.ik r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.se3.f(ik):void");
    }

    public final synchronized void g(ik ikVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            re3 re3Var = (re3) it.next();
            if (re3Var.a(ikVar)) {
                it.remove();
                boolean equals = re3Var.a.equals(this.f);
                if (equals) {
                    a(re3Var);
                }
                if (re3Var.e) {
                    if (z && equals) {
                        boolean z2 = re3Var.f;
                    }
                    this.d.p(ikVar, re3Var.a);
                }
            }
        }
        e(ikVar);
    }
}
