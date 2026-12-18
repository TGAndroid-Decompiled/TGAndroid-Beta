package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class fh3 {
    public static final f60 h = new f60((byte) 2);
    public static final Random i = new Random();
    public v57 d;
    public String f;
    public final tac a = new tac();
    public final rac b = new rac();
    public final HashMap c = new HashMap();
    public uac e = uac.a;
    public long g = -1;

    public final void a(eh3 eh3Var) {
        long j = eh3Var.c;
        if (j != -1 && eh3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(pk pkVar) {
        v57 v57Var;
        String str = this.f;
        if (str != null) {
            eh3 eh3Var = (eh3) this.c.get(str);
            eh3Var.getClass();
            a(eh3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            eh3 eh3Var2 = (eh3) it.next();
            it.remove();
            if (eh3Var2.e && (v57Var = this.d) != null) {
                v57Var.q(pkVar, eh3Var2.a);
            }
        }
    }

    public final defpackage.eh3 c(int r19, defpackage.sb7 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh3.c(int, sb7):eh3");
    }

    public final synchronized String d(uac uacVar, sb7 sb7Var) {
        return c(uacVar.g(sb7Var.a, this.b).c, sb7Var).a;
    }

    public final void e(pk pkVar) {
        sb7 sb7Var;
        uac uacVar = pkVar.b;
        int i2 = pkVar.c;
        sb7 sb7Var2 = pkVar.d;
        boolean p = uacVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                eh3 eh3Var = (eh3) hashMap.get(str);
                eh3Var.getClass();
                a(eh3Var);
                return;
            }
            return;
        }
        eh3 eh3Var2 = (eh3) hashMap.get(str);
        this.f = c(i2, sb7Var2).a;
        f(pkVar);
        if (sb7Var2 != null) {
            long j = sb7Var2.d;
            if (sb7Var2.c()) {
                if (eh3Var2 == null || eh3Var2.c != j || (sb7Var = eh3Var2.d) == null || sb7Var.b != sb7Var2.b || sb7Var.c != sb7Var2.c) {
                    c(i2, new sb7(j, sb7Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.pk r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fh3.f(pk):void");
    }

    public final synchronized void g(pk pkVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            eh3 eh3Var = (eh3) it.next();
            if (eh3Var.a(pkVar)) {
                it.remove();
                boolean equals = eh3Var.a.equals(this.f);
                if (equals) {
                    a(eh3Var);
                }
                if (eh3Var.e) {
                    if (z && equals) {
                        boolean z2 = eh3Var.f;
                    }
                    this.d.q(pkVar, eh3Var.a);
                }
            }
        }
        e(pkVar);
    }
}
