package defpackage;

import android.os.Looper;
import java.util.Map;
public class bn7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final ex9 b = new ex9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final lv3 j;

    public bn7() {
        Object obj = k;
        this.f = obj;
        this.j = new lv3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        wr.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        nmb.g(rw6.o("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(xc6 xc6Var) {
        if (xc6Var.b) {
            if (!xc6Var.e()) {
                xc6Var.a(false);
                return;
            }
            int i = xc6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            xc6Var.c = i2;
            xc6Var.a.C0(this.e);
        }
    }

    public final void c(xc6 xc6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (xc6Var != null) {
                b(xc6Var);
                xc6Var = null;
            } else {
                ex9 ex9Var = this.b;
                cx9 cx9Var = new cx9(ex9Var);
                ex9Var.c.put(cx9Var, Boolean.FALSE);
                while (cx9Var.hasNext()) {
                    b((xc6) ((Map.Entry) cx9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(k66 k66Var, gv7 gv7Var) {
        Object obj;
        a("observe");
        if (k66Var.m().b != b66.a) {
            wc6 wc6Var = new wc6(this, k66Var, gv7Var);
            ex9 ex9Var = this.b;
            bx9 h = ex9Var.h(gv7Var);
            if (h != null) {
                obj = h.b;
            } else {
                bx9 bx9Var = new bx9(gv7Var, wc6Var);
                ex9Var.d++;
                bx9 bx9Var2 = ex9Var.b;
                if (bx9Var2 == null) {
                    ex9Var.a = bx9Var;
                    ex9Var.b = bx9Var;
                } else {
                    bx9Var2.c = bx9Var;
                    bx9Var.d = bx9Var2;
                    ex9Var.b = bx9Var;
                }
                obj = null;
            }
            xc6 xc6Var = (xc6) obj;
            if (xc6Var != null) {
                if (xc6Var.d(k66Var)) {
                    return;
                }
                te6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            k66Var.m().a(wc6Var);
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

    public void h(gv7 gv7Var) {
        a("removeObserver");
        xc6 xc6Var = (xc6) this.b.i(gv7Var);
        if (xc6Var == null) {
            return;
        }
        xc6Var.c();
        xc6Var.a(false);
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
