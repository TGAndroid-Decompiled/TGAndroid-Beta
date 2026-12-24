package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class ji3 {
    public static final f70 h = new f70((byte) 2);
    public static final Random i = new Random();
    public h77 d;
    public String f;
    public final vcc a = new vcc();
    public final tcc b = new tcc();
    public final HashMap c = new HashMap();
    public wcc e = wcc.a;
    public long g = -1;

    public final void a(ii3 ii3Var) {
        long j = ii3Var.c;
        if (j != -1 && ii3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(pl plVar) {
        h77 h77Var;
        String str = this.f;
        if (str != null) {
            ii3 ii3Var = (ii3) this.c.get(str);
            ii3Var.getClass();
            a(ii3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ii3 ii3Var2 = (ii3) it.next();
            it.remove();
            if (ii3Var2.e && (h77Var = this.d) != null) {
                h77Var.q(plVar, ii3Var2.a);
            }
        }
    }

    public final defpackage.ii3 c(int r19, defpackage.fd7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji3.c(int, fd7):ii3");
    }

    public final synchronized String d(wcc wccVar, fd7 fd7Var) {
        return c(wccVar.g(fd7Var.a, this.b).c, fd7Var).a;
    }

    public final void e(pl plVar) {
        fd7 fd7Var;
        wcc wccVar = plVar.b;
        int i2 = plVar.c;
        fd7 fd7Var2 = plVar.d;
        boolean p = wccVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ii3 ii3Var = (ii3) hashMap.get(str);
                ii3Var.getClass();
                a(ii3Var);
                return;
            }
            return;
        }
        ii3 ii3Var2 = (ii3) hashMap.get(str);
        this.f = c(i2, fd7Var2).a;
        f(plVar);
        if (fd7Var2 != null) {
            long j = fd7Var2.d;
            if (fd7Var2.c()) {
                if (ii3Var2 == null || ii3Var2.c != j || (fd7Var = ii3Var2.d) == null || fd7Var.b != fd7Var2.b || fd7Var.c != fd7Var2.c) {
                    c(i2, new fd7(j, fd7Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.pl r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji3.f(pl):void");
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
            ii3 ii3Var = (ii3) it.next();
            if (ii3Var.a(plVar)) {
                it.remove();
                boolean equals = ii3Var.a.equals(this.f);
                if (equals) {
                    a(ii3Var);
                }
                if (ii3Var.e) {
                    if (z && equals) {
                        boolean z2 = ii3Var.f;
                    }
                    this.d.q(plVar, ii3Var.a);
                }
            }
        }
        e(plVar);
    }
}
