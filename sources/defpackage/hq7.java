package defpackage;

import android.os.Looper;
import java.util.Map;
public class hq7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final r0a b = new r0a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final qu3 j;

    public hq7() {
        Object obj = k;
        this.f = obj;
        this.j = new qu3(this, (byte) 26);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        jt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        vce.b(ss6.o("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(ng6 ng6Var) {
        if (ng6Var.b) {
            if (!ng6Var.e()) {
                ng6Var.a(false);
                return;
            }
            int i = ng6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            ng6Var.c = i2;
            ng6Var.a.G0(this.e);
        }
    }

    public final void c(ng6 ng6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (ng6Var != null) {
                b(ng6Var);
                ng6Var = null;
            } else {
                r0a r0aVar = this.b;
                p0a p0aVar = new p0a(r0aVar);
                r0aVar.c.put(p0aVar, Boolean.FALSE);
                while (p0aVar.hasNext()) {
                    b((ng6) ((Map.Entry) p0aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(da6 da6Var, pz7 pz7Var) {
        Object obj;
        a("observe");
        if (da6Var.m().b != u96.a) {
            mg6 mg6Var = new mg6(this, da6Var, pz7Var);
            r0a r0aVar = this.b;
            o0a c = r0aVar.c(pz7Var);
            if (c != null) {
                obj = c.b;
            } else {
                o0a o0aVar = new o0a(pz7Var, mg6Var);
                r0aVar.d++;
                o0a o0aVar2 = r0aVar.b;
                if (o0aVar2 == null) {
                    r0aVar.a = o0aVar;
                    r0aVar.b = o0aVar;
                } else {
                    o0aVar2.c = o0aVar;
                    o0aVar.d = o0aVar2;
                    r0aVar.b = o0aVar;
                }
                obj = null;
            }
            ng6 ng6Var = (ng6) obj;
            if (ng6Var != null) {
                if (ng6Var.d(da6Var)) {
                    return;
                }
                ji6.l("Cannot add the same observer with different lifecycles");
                return;
            }
            da6Var.m().a(mg6Var);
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

    public void h(pz7 pz7Var) {
        a("removeObserver");
        ng6 ng6Var = (ng6) this.b.g(pz7Var);
        if (ng6Var == null) {
            return;
        }
        ng6Var.c();
        ng6Var.a(false);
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
