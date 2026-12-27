package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class ai3 {
    public static final d70 h = new d70((byte) 2);
    public static final Random i = new Random();
    public a77 d;
    public String f;
    public final zvd a = new zvd();
    public final xvd b = new xvd();
    public final HashMap c = new HashMap();
    public awd e = awd.a;
    public long g = -1;

    public final void a(zh3 zh3Var) {
        long j = zh3Var.c;
        if (j != -1 && zh3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(nl nlVar) {
        a77 a77Var;
        String str = this.f;
        if (str != null) {
            zh3 zh3Var = (zh3) this.c.get(str);
            zh3Var.getClass();
            a(zh3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            zh3 zh3Var2 = (zh3) it.next();
            it.remove();
            if (zh3Var2.e && (a77Var = this.d) != null) {
                a77Var.q(nlVar, zh3Var2.a);
            }
        }
    }

    public final defpackage.zh3 c(int r19, defpackage.xc7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai3.c(int, xc7):zh3");
    }

    public final synchronized String d(awd awdVar, xc7 xc7Var) {
        return c(awdVar.g(xc7Var.a, this.b).c, xc7Var).a;
    }

    public final void e(nl nlVar) {
        xc7 xc7Var;
        awd awdVar = nlVar.b;
        int i2 = nlVar.c;
        xc7 xc7Var2 = nlVar.d;
        boolean p = awdVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                zh3 zh3Var = (zh3) hashMap.get(str);
                zh3Var.getClass();
                a(zh3Var);
                return;
            }
            return;
        }
        zh3 zh3Var2 = (zh3) hashMap.get(str);
        this.f = c(i2, xc7Var2).a;
        f(nlVar);
        if (xc7Var2 != null) {
            long j = xc7Var2.d;
            if (xc7Var2.c()) {
                if (zh3Var2 == null || zh3Var2.c != j || (xc7Var = zh3Var2.d) == null || xc7Var.b != xc7Var2.b || xc7Var.c != xc7Var2.c) {
                    c(i2, new xc7(j, xc7Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.nl r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ai3.f(nl):void");
    }

    public final synchronized void g(nl nlVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            zh3 zh3Var = (zh3) it.next();
            if (zh3Var.a(nlVar)) {
                it.remove();
                boolean equals = zh3Var.a.equals(this.f);
                if (equals) {
                    a(zh3Var);
                }
                if (zh3Var.e) {
                    if (z && equals) {
                        boolean z2 = zh3Var.f;
                    }
                    this.d.q(nlVar, zh3Var.a);
                }
            }
        }
        e(nlVar);
    }
}
