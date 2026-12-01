package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class td3 {
    public static final v40 h = new v40((byte) 2);
    public static final Random i = new Random();
    public ax6 d;
    public String f;
    public final bxb a = new bxb();
    public final zwb b = new zwb();
    public final HashMap c = new HashMap();
    public cxb e = cxb.a;
    public long g = -1;

    public final void a(sd3 sd3Var) {
        long j = sd3Var.c;
        if (j != -1 && sd3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(tj tjVar) {
        ax6 ax6Var;
        String str = this.f;
        if (str != null) {
            sd3 sd3Var = (sd3) this.c.get(str);
            sd3Var.getClass();
            a(sd3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            sd3 sd3Var2 = (sd3) it.next();
            it.remove();
            if (sd3Var2.e && (ax6Var = this.d) != null) {
                ax6Var.p(tjVar, sd3Var2.a);
            }
        }
    }

    public final defpackage.sd3 c(int r19, defpackage.z27 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td3.c(int, z27):sd3");
    }

    public final synchronized String d(cxb cxbVar, z27 z27Var) {
        return c(cxbVar.g(z27Var.a, this.b).c, z27Var).a;
    }

    public final void e(tj tjVar) {
        z27 z27Var;
        cxb cxbVar = tjVar.b;
        int i2 = tjVar.c;
        z27 z27Var2 = tjVar.d;
        boolean p = cxbVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                sd3 sd3Var = (sd3) hashMap.get(str);
                sd3Var.getClass();
                a(sd3Var);
                return;
            }
            return;
        }
        sd3 sd3Var2 = (sd3) hashMap.get(str);
        this.f = c(i2, z27Var2).a;
        f(tjVar);
        if (z27Var2 != null) {
            long j = z27Var2.d;
            if (z27Var2.c()) {
                if (sd3Var2 == null || sd3Var2.c != j || (z27Var = sd3Var2.d) == null || z27Var.b != z27Var2.b || z27Var.c != z27Var2.c) {
                    c(i2, new z27(j, z27Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.tj r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.td3.f(tj):void");
    }

    public final synchronized void g(tj tjVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            sd3 sd3Var = (sd3) it.next();
            if (sd3Var.a(tjVar)) {
                it.remove();
                boolean equals = sd3Var.a.equals(this.f);
                if (equals) {
                    a(sd3Var);
                }
                if (sd3Var.e) {
                    if (z && equals) {
                        boolean z2 = sd3Var.f;
                    }
                    this.d.p(tjVar, sd3Var.a);
                }
            }
        }
        e(tjVar);
    }
}
