package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class hi3 {
    public static final f70 h = new f70((byte) 2);
    public static final Random i = new Random();
    public s67 d;
    public String f;
    public final kbc a = new kbc();
    public final ibc b = new ibc();
    public final HashMap c = new HashMap();
    public lbc e = lbc.a;
    public long g = -1;

    public final void a(gi3 gi3Var) {
        long j = gi3Var.c;
        if (j != -1 && gi3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(pl plVar) {
        s67 s67Var;
        String str = this.f;
        if (str != null) {
            gi3 gi3Var = (gi3) this.c.get(str);
            gi3Var.getClass();
            a(gi3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            gi3 gi3Var2 = (gi3) it.next();
            it.remove();
            if (gi3Var2.e && (s67Var = this.d) != null) {
                s67Var.q(plVar, gi3Var2.a);
            }
        }
    }

    public final defpackage.gi3 c(int r19, defpackage.qc7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi3.c(int, qc7):gi3");
    }

    public final synchronized String d(lbc lbcVar, qc7 qc7Var) {
        return c(lbcVar.g(qc7Var.a, this.b).c, qc7Var).a;
    }

    public final void e(pl plVar) {
        qc7 qc7Var;
        lbc lbcVar = plVar.b;
        int i2 = plVar.c;
        qc7 qc7Var2 = plVar.d;
        boolean p = lbcVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                gi3 gi3Var = (gi3) hashMap.get(str);
                gi3Var.getClass();
                a(gi3Var);
                return;
            }
            return;
        }
        gi3 gi3Var2 = (gi3) hashMap.get(str);
        this.f = c(i2, qc7Var2).a;
        f(plVar);
        if (qc7Var2 != null) {
            long j = qc7Var2.d;
            if (qc7Var2.c()) {
                if (gi3Var2 == null || gi3Var2.c != j || (qc7Var = gi3Var2.d) == null || qc7Var.b != qc7Var2.b || qc7Var.c != qc7Var2.c) {
                    c(i2, new qc7(j, qc7Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.pl r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hi3.f(pl):void");
    }

    public final synchronized void g(pl plVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            gi3 gi3Var = (gi3) it.next();
            if (gi3Var.a(plVar)) {
                it.remove();
                boolean equals = gi3Var.a.equals(this.f);
                if (equals) {
                    a(gi3Var);
                }
                if (gi3Var.e) {
                    if (z && equals) {
                        boolean z2 = gi3Var.f;
                    }
                    this.d.q(plVar, gi3Var.a);
                }
            }
        }
        e(plVar);
    }
}
