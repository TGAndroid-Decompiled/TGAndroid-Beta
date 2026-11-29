package defpackage;

import android.os.Looper;
import java.util.Map;
public class vl7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final hv9 b = new hv9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final e14 j;

    public vl7() {
        Object obj = k;
        this.f = obj;
        this.j = new e14(this, (byte) 21);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        xs.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        okb.g(te4.y("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(rb6 rb6Var) {
        if (rb6Var.b) {
            if (!rb6Var.e()) {
                rb6Var.a(false);
                return;
            }
            int i = rb6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            rb6Var.c = i2;
            rb6Var.a.d1(this.e);
        }
    }

    public final void c(rb6 rb6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (rb6Var != null) {
                b(rb6Var);
                rb6Var = null;
            } else {
                hv9 hv9Var = this.b;
                fv9 fv9Var = new fv9(hv9Var);
                hv9Var.c.put(fv9Var, Boolean.FALSE);
                while (fv9Var.hasNext()) {
                    b((rb6) ((Map.Entry) fv9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(f56 f56Var, ht7 ht7Var) {
        Object obj;
        a("observe");
        if (f56Var.m().b != w46.a) {
            qb6 qb6Var = new qb6(this, f56Var, ht7Var);
            hv9 hv9Var = this.b;
            ev9 h = hv9Var.h(ht7Var);
            if (h != null) {
                obj = h.b;
            } else {
                ev9 ev9Var = new ev9(ht7Var, qb6Var);
                hv9Var.d++;
                ev9 ev9Var2 = hv9Var.b;
                if (ev9Var2 == null) {
                    hv9Var.a = ev9Var;
                    hv9Var.b = ev9Var;
                } else {
                    ev9Var2.c = ev9Var;
                    ev9Var.d = ev9Var2;
                    hv9Var.b = ev9Var;
                }
                obj = null;
            }
            rb6 rb6Var = (rb6) obj;
            if (rb6Var != null) {
                if (rb6Var.d(f56Var)) {
                    return;
                }
                no5.i("Cannot add the same observer with different lifecycles");
                return;
            }
            f56Var.m().a(qb6Var);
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
        xs.a().b(this.j);
    }

    public void h(ht7 ht7Var) {
        a("removeObserver");
        rb6 rb6Var = (rb6) this.b.i(ht7Var);
        if (rb6Var == null) {
            return;
        }
        rb6Var.c();
        rb6Var.a(false);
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
