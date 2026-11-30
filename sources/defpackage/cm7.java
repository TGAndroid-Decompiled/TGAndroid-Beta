package defpackage;

import android.os.Looper;
import java.util.Map;
public class cm7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final fw9 b = new fw9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final l04 j;

    public cm7() {
        Object obj = k;
        this.f = obj;
        this.j = new l04(this, (byte) 21);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        xr.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        llb.g(uv6.o("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(ac6 ac6Var) {
        if (ac6Var.b) {
            if (!ac6Var.e()) {
                ac6Var.a(false);
                return;
            }
            int i = ac6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            ac6Var.c = i2;
            ac6Var.a.d1(this.e);
        }
    }

    public final void c(ac6 ac6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (ac6Var != null) {
                b(ac6Var);
                ac6Var = null;
            } else {
                fw9 fw9Var = this.b;
                dw9 dw9Var = new dw9(fw9Var);
                fw9Var.c.put(dw9Var, Boolean.FALSE);
                while (dw9Var.hasNext()) {
                    b((ac6) ((Map.Entry) dw9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(n56 n56Var, fu7 fu7Var) {
        Object obj;
        a("observe");
        if (n56Var.m().b != e56.a) {
            zb6 zb6Var = new zb6(this, n56Var, fu7Var);
            fw9 fw9Var = this.b;
            cw9 h = fw9Var.h(fu7Var);
            if (h != null) {
                obj = h.b;
            } else {
                cw9 cw9Var = new cw9(fu7Var, zb6Var);
                fw9Var.d++;
                cw9 cw9Var2 = fw9Var.b;
                if (cw9Var2 == null) {
                    fw9Var.a = cw9Var;
                    fw9Var.b = cw9Var;
                } else {
                    cw9Var2.c = cw9Var;
                    cw9Var.d = cw9Var2;
                    fw9Var.b = cw9Var;
                }
                obj = null;
            }
            ac6 ac6Var = (ac6) obj;
            if (ac6Var != null) {
                if (ac6Var.d(n56Var)) {
                    return;
                }
                wd6.i("Cannot add the same observer with different lifecycles");
                return;
            }
            n56Var.m().a(zb6Var);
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
        xr.a().b(this.j);
    }

    public void h(fu7 fu7Var) {
        a("removeObserver");
        ac6 ac6Var = (ac6) this.b.i(fu7Var);
        if (ac6Var == null) {
            return;
        }
        ac6Var.c();
        ac6Var.a(false);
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
