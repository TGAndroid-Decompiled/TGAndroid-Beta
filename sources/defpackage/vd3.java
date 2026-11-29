package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class vd3 {
    public static final l50 h = new l50((byte) 2);
    public static final Random i = new Random();
    public tv6 d;
    public String f;
    public final bvb a = new bvb();
    public final zub b = new zub();
    public final HashMap c = new HashMap();
    public cvb e = cvb.a;
    public long g = -1;

    public final void a(ud3 ud3Var) {
        long j = ud3Var.c;
        if (j != -1 && ud3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(uk ukVar) {
        tv6 tv6Var;
        String str = this.f;
        if (str != null) {
            ud3 ud3Var = (ud3) this.c.get(str);
            ud3Var.getClass();
            a(ud3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ud3 ud3Var2 = (ud3) it.next();
            it.remove();
            if (ud3Var2.e && (tv6Var = this.d) != null) {
                tv6Var.p(ukVar, ud3Var2.a);
            }
        }
    }

    public final defpackage.ud3 c(int r19, defpackage.s17 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd3.c(int, s17):ud3");
    }

    public final synchronized String d(cvb cvbVar, s17 s17Var) {
        return c(cvbVar.g(s17Var.a, this.b).c, s17Var).a;
    }

    public final void e(uk ukVar) {
        s17 s17Var;
        cvb cvbVar = ukVar.b;
        int i2 = ukVar.c;
        s17 s17Var2 = ukVar.d;
        boolean p = cvbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ud3 ud3Var = (ud3) hashMap.get(str);
                ud3Var.getClass();
                a(ud3Var);
                return;
            }
            return;
        }
        ud3 ud3Var2 = (ud3) hashMap.get(str);
        this.f = c(i2, s17Var2).a;
        f(ukVar);
        if (s17Var2 != null) {
            long j = s17Var2.d;
            if (s17Var2.c()) {
                if (ud3Var2 == null || ud3Var2.c != j || (s17Var = ud3Var2.d) == null || s17Var.b != s17Var2.b || s17Var.c != s17Var2.c) {
                    c(i2, new s17(j, s17Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.uk r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vd3.f(uk):void");
    }

    public final synchronized void g(uk ukVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ud3 ud3Var = (ud3) it.next();
            if (ud3Var.a(ukVar)) {
                it.remove();
                boolean equals = ud3Var.a.equals(this.f);
                if (equals) {
                    a(ud3Var);
                }
                if (ud3Var.e) {
                    if (z && equals) {
                        boolean z2 = ud3Var.f;
                    }
                    this.d.p(ukVar, ud3Var.a);
                }
            }
        }
        e(ukVar);
    }
}
