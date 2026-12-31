package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class pd3 {
    public static final j60 h = new j60((byte) 2);
    public static final Random i = new Random();
    public nx6 d;
    public String f;
    public final yye a = new yye();
    public final wye b = new wye();
    public final HashMap c = new HashMap();
    public zye e = zye.a;
    public long g = -1;

    public final void a(od3 od3Var) {
        long j = od3Var.c;
        if (j != -1 && od3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(cl clVar) {
        nx6 nx6Var;
        String str = this.f;
        if (str != null) {
            od3 od3Var = (od3) this.c.get(str);
            od3Var.getClass();
            a(od3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            od3 od3Var2 = (od3) it.next();
            it.remove();
            if (od3Var2.e && (nx6Var = this.d) != null) {
                nx6Var.p(clVar, od3Var2.a);
            }
        }
    }

    public final defpackage.od3 c(int r19, defpackage.k37 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd3.c(int, k37):od3");
    }

    public final synchronized String d(zye zyeVar, k37 k37Var) {
        return c(zyeVar.g(k37Var.a, this.b).c, k37Var).a;
    }

    public final void e(cl clVar) {
        k37 k37Var;
        zye zyeVar = clVar.b;
        int i2 = clVar.c;
        k37 k37Var2 = clVar.d;
        boolean p = zyeVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                od3 od3Var = (od3) hashMap.get(str);
                od3Var.getClass();
                a(od3Var);
                return;
            }
            return;
        }
        od3 od3Var2 = (od3) hashMap.get(str);
        this.f = c(i2, k37Var2).a;
        f(clVar);
        if (k37Var2 != null) {
            long j = k37Var2.d;
            if (k37Var2.c()) {
                if (od3Var2 == null || od3Var2.c != j || (k37Var = od3Var2.d) == null || k37Var.b != k37Var2.b || k37Var.c != k37Var2.c) {
                    c(i2, new k37(j, k37Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.cl r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd3.f(cl):void");
    }

    public final synchronized void g(cl clVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            od3 od3Var = (od3) it.next();
            if (od3Var.a(clVar)) {
                it.remove();
                boolean equals = od3Var.a.equals(this.f);
                if (equals) {
                    a(od3Var);
                }
                if (od3Var.e) {
                    if (z && equals) {
                        boolean z2 = od3Var.f;
                    }
                    this.d.p(clVar, od3Var.a);
                }
            }
        }
        e(clVar);
    }
}
