package defpackage;

import android.os.Looper;
import java.util.Map;
public class cn7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final ix9 b = new ix9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final lv3 j;

    public cn7() {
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
        rmb.g(rw6.o("Cannot invoke ", str, " on a background thread"));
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
                ix9 ix9Var = this.b;
                gx9 gx9Var = new gx9(ix9Var);
                ix9Var.c.put(gx9Var, Boolean.FALSE);
                while (gx9Var.hasNext()) {
                    b((xc6) ((Map.Entry) gx9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(k66 k66Var, kv7 kv7Var) {
        Object obj;
        a("observe");
        if (k66Var.m().b != b66.a) {
            wc6 wc6Var = new wc6(this, k66Var, kv7Var);
            ix9 ix9Var = this.b;
            fx9 h = ix9Var.h(kv7Var);
            if (h != null) {
                obj = h.b;
            } else {
                fx9 fx9Var = new fx9(kv7Var, wc6Var);
                ix9Var.d++;
                fx9 fx9Var2 = ix9Var.b;
                if (fx9Var2 == null) {
                    ix9Var.a = fx9Var;
                    ix9Var.b = fx9Var;
                } else {
                    fx9Var2.c = fx9Var;
                    fx9Var.d = fx9Var2;
                    ix9Var.b = fx9Var;
                }
                obj = null;
            }
            xc6 xc6Var = (xc6) obj;
            if (xc6Var != null) {
                if (xc6Var.d(k66Var)) {
                    return;
                }
                te6.i("Cannot add the same observer with different lifecycles");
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

    public void h(kv7 kv7Var) {
        a("removeObserver");
        xc6 xc6Var = (xc6) this.b.i(kv7Var);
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
