package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class ne3 {
    public static final j50 h = new j50((byte) 2);
    public static final Random i = new Random();
    public tx6 d;
    public String f;
    public final vxb a = new vxb();
    public final txb b = new txb();
    public final HashMap c = new HashMap();
    public wxb e = wxb.a;
    public long g = -1;

    public final void a(me3 me3Var) {
        long j = me3Var.c;
        if (j != -1 && me3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ck ckVar) {
        tx6 tx6Var;
        String str = this.f;
        if (str != null) {
            me3 me3Var = (me3) this.c.get(str);
            me3Var.getClass();
            a(me3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            me3 me3Var2 = (me3) it.next();
            it.remove();
            if (me3Var2.e && (tx6Var = this.d) != null) {
                tx6Var.p(ckVar, me3Var2.a);
            }
        }
    }

    public final defpackage.me3 c(int r19, defpackage.t37 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne3.c(int, t37):me3");
    }

    public final synchronized String d(wxb wxbVar, t37 t37Var) {
        return c(wxbVar.g(t37Var.a, this.b).c, t37Var).a;
    }

    public final void e(ck ckVar) {
        t37 t37Var;
        wxb wxbVar = ckVar.b;
        int i2 = ckVar.c;
        t37 t37Var2 = ckVar.d;
        boolean p = wxbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                me3 me3Var = (me3) hashMap.get(str);
                me3Var.getClass();
                a(me3Var);
                return;
            }
            return;
        }
        me3 me3Var2 = (me3) hashMap.get(str);
        this.f = c(i2, t37Var2).a;
        f(ckVar);
        if (t37Var2 != null) {
            long j = t37Var2.d;
            if (t37Var2.c()) {
                if (me3Var2 == null || me3Var2.c != j || (t37Var = me3Var2.d) == null || t37Var.b != t37Var2.b || t37Var.c != t37Var2.c) {
                    c(i2, new t37(j, t37Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.ck r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne3.f(ck):void");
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
            me3 me3Var = (me3) it.next();
            if (me3Var.a(ckVar)) {
                it.remove();
                boolean equals = me3Var.a.equals(this.f);
                if (equals) {
                    a(me3Var);
                }
                if (me3Var.e) {
                    if (z && equals) {
                        boolean z2 = me3Var.f;
                    }
                    this.d.p(ckVar, me3Var.a);
                }
            }
        }
        e(ckVar);
    }
}
