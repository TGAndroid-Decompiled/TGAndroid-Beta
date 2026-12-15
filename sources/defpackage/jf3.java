package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class jf3 {
    public static final u50 h = new u50((byte) 2);
    public static final Random i = new Random();
    public xz6 d;
    public String f;
    public final z1c a = new z1c();
    public final x1c b = new x1c();
    public final HashMap c = new HashMap();
    public a2c e = a2c.a;
    public long g = -1;

    public final void a(if3 if3Var) {
        long j = if3Var.c;
        if (j != -1 && if3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(ok okVar) {
        xz6 xz6Var;
        String str = this.f;
        if (str != null) {
            if3 if3Var = (if3) this.c.get(str);
            if3Var.getClass();
            a(if3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            if3 if3Var2 = (if3) it.next();
            it.remove();
            if (if3Var2.e && (xz6Var = this.d) != null) {
                xz6Var.p(okVar, if3Var2.a);
            }
        }
    }

    public final defpackage.if3 c(int r19, defpackage.w57 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf3.c(int, w57):if3");
    }

    public final synchronized String d(a2c a2cVar, w57 w57Var) {
        return c(a2cVar.g(w57Var.a, this.b).c, w57Var).a;
    }

    public final void e(ok okVar) {
        w57 w57Var;
        a2c a2cVar = okVar.b;
        int i2 = okVar.c;
        w57 w57Var2 = okVar.d;
        boolean p = a2cVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                if3 if3Var = (if3) hashMap.get(str);
                if3Var.getClass();
                a(if3Var);
                return;
            }
            return;
        }
        if3 if3Var2 = (if3) hashMap.get(str);
        this.f = c(i2, w57Var2).a;
        f(okVar);
        if (w57Var2 != null) {
            long j = w57Var2.d;
            if (w57Var2.c()) {
                if (if3Var2 == null || if3Var2.c != j || (w57Var = if3Var2.d) == null || w57Var.b != w57Var2.b || w57Var.c != w57Var2.c) {
                    c(i2, new w57(j, w57Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.ok r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jf3.f(ok):void");
    }

    public final synchronized void g(ok okVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            if3 if3Var = (if3) it.next();
            if (if3Var.a(okVar)) {
                it.remove();
                boolean equals = if3Var.a.equals(this.f);
                if (equals) {
                    a(if3Var);
                }
                if (if3Var.e) {
                    if (z && equals) {
                        boolean z2 = if3Var.f;
                    }
                    this.d.p(okVar, if3Var.a);
                }
            }
        }
        e(okVar);
    }
}
