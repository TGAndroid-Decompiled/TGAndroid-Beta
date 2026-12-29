package defpackage;

import android.os.Looper;
import java.util.Map;
public class mr7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final k2a b = new k2a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final ru3 j;

    public mr7() {
        Object obj = k;
        this.f = obj;
        this.j = new ru3(this, (byte) 26);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        jt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        rfe.b(zt6.o("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(rg6 rg6Var) {
        if (rg6Var.b) {
            if (!rg6Var.e()) {
                rg6Var.a(false);
                return;
            }
            int i = rg6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            rg6Var.c = i2;
            rg6Var.a.G0(this.e);
        }
    }

    public final void c(rg6 rg6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (rg6Var != null) {
                b(rg6Var);
                rg6Var = null;
            } else {
                k2a k2aVar = this.b;
                i2a i2aVar = new i2a(k2aVar);
                k2aVar.c.put(i2aVar, Boolean.FALSE);
                while (i2aVar.hasNext()) {
                    b((rg6) ((Map.Entry) i2aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(ha6 ha6Var, v08 v08Var) {
        Object obj;
        a("observe");
        if (ha6Var.m().b != y96.a) {
            qg6 qg6Var = new qg6(this, ha6Var, v08Var);
            k2a k2aVar = this.b;
            h2a c = k2aVar.c(v08Var);
            if (c != null) {
                obj = c.b;
            } else {
                h2a h2aVar = new h2a(v08Var, qg6Var);
                k2aVar.d++;
                h2a h2aVar2 = k2aVar.b;
                if (h2aVar2 == null) {
                    k2aVar.a = h2aVar;
                    k2aVar.b = h2aVar;
                } else {
                    h2aVar2.c = h2aVar;
                    h2aVar.d = h2aVar2;
                    k2aVar.b = h2aVar;
                }
                obj = null;
            }
            rg6 rg6Var = (rg6) obj;
            if (rg6Var != null) {
                if (rg6Var.d(ha6Var)) {
                    return;
                }
                ej6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            ha6Var.m().a(qg6Var);
        }
    }

    public final void g(Object obj) {
        boolean z;
        synchronized (this.a) {
            if (this.f == k) {
                z = true;
            } else {
                z = false;
            }
            this.f = obj;
        }
        if (!z) {
            return;
        }
        jt.a().b(this.j);
    }

    public void h(v08 v08Var) {
        a("removeObserver");
        rg6 rg6Var = (rg6) this.b.g(v08Var);
        if (rg6Var == null) {
            return;
        }
        rg6Var.c();
        rg6Var.a(false);
    }

    public final void i(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }

    public void e() {
    }

    public void f() {
    }
}
