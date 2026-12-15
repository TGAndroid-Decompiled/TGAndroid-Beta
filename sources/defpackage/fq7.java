package defpackage;

import android.os.Looper;
import java.util.Map;
public class fq7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final o1a b = new o1a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final ex3 j;

    public fq7() {
        Object obj = k;
        this.f = obj;
        this.j = new ex3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        vrb.b(jo4.x("Cannot invoke ", str, " on a background thread"));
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
            ng6Var.a.A2(this.e);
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
                o1a o1aVar = this.b;
                m1a m1aVar = new m1a(o1aVar);
                o1aVar.c.put(m1aVar, Boolean.FALSE);
                while (m1aVar.hasNext()) {
                    b((ng6) ((Map.Entry) m1aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(aa6 aa6Var, lz7 lz7Var) {
        Object obj;
        a("observe");
        if (aa6Var.m().b != r96.a) {
            mg6 mg6Var = new mg6(this, aa6Var, lz7Var);
            o1a o1aVar = this.b;
            l1a h = o1aVar.h(lz7Var);
            if (h != null) {
                obj = h.b;
            } else {
                l1a l1aVar = new l1a(lz7Var, mg6Var);
                o1aVar.d++;
                l1a l1aVar2 = o1aVar.b;
                if (l1aVar2 == null) {
                    o1aVar.a = l1aVar;
                    o1aVar.b = l1aVar;
                } else {
                    l1aVar2.c = l1aVar;
                    l1aVar.d = l1aVar2;
                    o1aVar.b = l1aVar;
                }
                obj = null;
            }
            ng6 ng6Var = (ng6) obj;
            if (ng6Var != null) {
                if (ng6Var.d(aa6Var)) {
                    return;
                }
                ji6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            aa6Var.m().a(mg6Var);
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
        ws.a().b(this.j);
    }

    public void h(lz7 lz7Var) {
        a("removeObserver");
        ng6 ng6Var = (ng6) this.b.i(lz7Var);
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
