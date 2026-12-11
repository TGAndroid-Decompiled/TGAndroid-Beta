package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
public final class ve3 {
    public static final t50 h = new t50((byte) 2);
    public static final Random i = new Random();
    public cz6 d;
    public String f;
    public final i0c a = new i0c();
    public final g0c b = new g0c();
    public final HashMap c = new HashMap();
    public j0c e = j0c.a;
    public long g = -1;

    public final void a(ue3 ue3Var) {
        long j = ue3Var.c;
        if (j != -1 && ue3Var.e) {
            this.g = j;
        }
        this.f = null;
    }

    public final synchronized void b(nk nkVar) {
        cz6 cz6Var;
        String str = this.f;
        if (str != null) {
            ue3 ue3Var = (ue3) this.c.get(str);
            ue3Var.getClass();
            a(ue3Var);
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ue3 ue3Var2 = (ue3) it.next();
            it.remove();
            if (ue3Var2.e && (cz6Var = this.d) != null) {
                cz6Var.p(nkVar, ue3Var2.a);
            }
        }
    }

    public final defpackage.ue3 c(int r19, defpackage.b57 r20) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve3.c(int, b57):ue3");
    }

    public final synchronized String d(j0c j0cVar, b57 b57Var) {
        return c(j0cVar.g(b57Var.a, this.b).c, b57Var).a;
    }

    public final void e(nk nkVar) {
        b57 b57Var;
        j0c j0cVar = nkVar.b;
        int i2 = nkVar.c;
        b57 b57Var2 = nkVar.d;
        boolean p = j0cVar.p();
        String str = this.f;
        HashMap hashMap = this.c;
        if (p) {
            if (str != null) {
                ue3 ue3Var = (ue3) hashMap.get(str);
                ue3Var.getClass();
                a(ue3Var);
                return;
            }
            return;
        }
        ue3 ue3Var2 = (ue3) hashMap.get(str);
        this.f = c(i2, b57Var2).a;
        f(nkVar);
        if (b57Var2 != null) {
            long j = b57Var2.d;
            if (b57Var2.c()) {
                if (ue3Var2 == null || ue3Var2.c != j || (b57Var = ue3Var2.d) == null || b57Var.b != b57Var2.b || b57Var.c != b57Var2.c) {
                    c(i2, new b57(j, b57Var2.a));
                    this.d.getClass();
                }
            }
        }
    }

    public final synchronized void f(defpackage.nk r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ve3.f(nk):void");
    }

    public final synchronized void g(nk nkVar, int i2) {
        boolean z;
        this.d.getClass();
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        Iterator it = this.c.values().iterator();
        while (it.hasNext()) {
            ue3 ue3Var = (ue3) it.next();
            if (ue3Var.a(nkVar)) {
                it.remove();
                boolean equals = ue3Var.a.equals(this.f);
                if (equals) {
                    a(ue3Var);
                }
                if (ue3Var.e) {
                    if (z && equals) {
                        boolean z2 = ue3Var.f;
                    }
                    this.d.p(nkVar, ue3Var.a);
                }
            }
        }
        e(nkVar);
    }
}
