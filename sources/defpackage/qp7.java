package defpackage;

import android.os.Looper;
import java.util.Map;
public class qp7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final l0a b = new l0a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final qw3 j;

    public qp7() {
        Object obj = k;
        this.f = obj;
        this.j = new qw3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        vs.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        bqb.d(bh4.y("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(nf6 nf6Var) {
        if (nf6Var.b) {
            if (!nf6Var.e()) {
                nf6Var.a(false);
                return;
            }
            int i = nf6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            nf6Var.c = i2;
            nf6Var.a.B(this.e);
        }
    }

    public final void c(nf6 nf6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (nf6Var != null) {
                b(nf6Var);
                nf6Var = null;
            } else {
                l0a l0aVar = this.b;
                j0a j0aVar = new j0a(l0aVar);
                l0aVar.c.put(j0aVar, Boolean.FALSE);
                while (j0aVar.hasNext()) {
                    b((nf6) ((Map.Entry) j0aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(b96 b96Var, vy7 vy7Var) {
        Object obj;
        a("observe");
        if (b96Var.m().b != s86.a) {
            mf6 mf6Var = new mf6(this, b96Var, vy7Var);
            l0a l0aVar = this.b;
            i0a h = l0aVar.h(vy7Var);
            if (h != null) {
                obj = h.b;
            } else {
                i0a i0aVar = new i0a(vy7Var, mf6Var);
                l0aVar.d++;
                i0a i0aVar2 = l0aVar.b;
                if (i0aVar2 == null) {
                    l0aVar.a = i0aVar;
                    l0aVar.b = i0aVar;
                } else {
                    i0aVar2.c = i0aVar;
                    i0aVar.d = i0aVar2;
                    l0aVar.b = i0aVar;
                }
                obj = null;
            }
            nf6 nf6Var = (nf6) obj;
            if (nf6Var != null) {
                if (nf6Var.d(b96Var)) {
                    return;
                }
                jh6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            b96Var.m().a(mf6Var);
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
        vs.a().b(this.j);
    }

    public void h(vy7 vy7Var) {
        a("removeObserver");
        nf6 nf6Var = (nf6) this.b.i(vy7Var);
        if (nf6Var == null) {
            return;
        }
        nf6Var.c();
        nf6Var.a(false);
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
