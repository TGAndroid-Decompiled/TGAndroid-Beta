package defpackage;

import android.os.Looper;
import java.util.Map;
public class cn7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final hx9 b = new hx9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final mv3 j;

    public cn7() {
        Object obj = k;
        this.f = obj;
        this.j = new mv3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        wr.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        qmb.g(sw6.o("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(yc6 yc6Var) {
        if (yc6Var.b) {
            if (!yc6Var.e()) {
                yc6Var.a(false);
                return;
            }
            int i = yc6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            yc6Var.c = i2;
            yc6Var.a.C0(this.e);
        }
    }

    public final void c(yc6 yc6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (yc6Var != null) {
                b(yc6Var);
                yc6Var = null;
            } else {
                hx9 hx9Var = this.b;
                fx9 fx9Var = new fx9(hx9Var);
                hx9Var.c.put(fx9Var, Boolean.FALSE);
                while (fx9Var.hasNext()) {
                    b((yc6) ((Map.Entry) fx9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(l66 l66Var, jv7 jv7Var) {
        Object obj;
        a("observe");
        if (l66Var.m().b != c66.a) {
            xc6 xc6Var = new xc6(this, l66Var, jv7Var);
            hx9 hx9Var = this.b;
            ex9 h = hx9Var.h(jv7Var);
            if (h != null) {
                obj = h.b;
            } else {
                ex9 ex9Var = new ex9(jv7Var, xc6Var);
                hx9Var.d++;
                ex9 ex9Var2 = hx9Var.b;
                if (ex9Var2 == null) {
                    hx9Var.a = ex9Var;
                    hx9Var.b = ex9Var;
                } else {
                    ex9Var2.c = ex9Var;
                    ex9Var.d = ex9Var2;
                    hx9Var.b = ex9Var;
                }
                obj = null;
            }
            yc6 yc6Var = (yc6) obj;
            if (yc6Var != null) {
                if (yc6Var.d(l66Var)) {
                    return;
                }
                ue6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            l66Var.m().a(xc6Var);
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
        wr.a().b(this.j);
    }

    public void h(jv7 jv7Var) {
        a("removeObserver");
        yc6 yc6Var = (yc6) this.b.i(jv7Var);
        if (yc6Var == null) {
            return;
        }
        yc6Var.c();
        yc6Var.a(false);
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
