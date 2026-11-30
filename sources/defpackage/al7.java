package defpackage;

import android.os.Looper;
import java.util.Map;
public class al7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final xu9 b = new xu9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final i04 j;

    public al7() {
        Object obj = k;
        this.f = obj;
        this.j = new i04(this, (byte) 21);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        xr.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        wtb.i(me4.y("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(va6 va6Var) {
        if (va6Var.b) {
            if (!va6Var.e()) {
                va6Var.a(false);
                return;
            }
            int i = va6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            va6Var.c = i2;
            va6Var.a.S0(this.e);
        }
    }

    public final void c(va6 va6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (va6Var != null) {
                b(va6Var);
                va6Var = null;
            } else {
                xu9 xu9Var = this.b;
                vu9 vu9Var = new vu9(xu9Var);
                xu9Var.c.put(vu9Var, Boolean.FALSE);
                while (vu9Var.hasNext()) {
                    b((va6) ((Map.Entry) vu9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(k46 k46Var, xs7 xs7Var) {
        Object obj;
        a("observe");
        if (k46Var.m().b != b46.a) {
            ua6 ua6Var = new ua6(this, k46Var, xs7Var);
            xu9 xu9Var = this.b;
            uu9 h = xu9Var.h(xs7Var);
            if (h != null) {
                obj = h.b;
            } else {
                uu9 uu9Var = new uu9(xs7Var, ua6Var);
                xu9Var.d++;
                uu9 uu9Var2 = xu9Var.b;
                if (uu9Var2 == null) {
                    xu9Var.a = uu9Var;
                    xu9Var.b = uu9Var;
                } else {
                    uu9Var2.c = uu9Var;
                    uu9Var.d = uu9Var2;
                    xu9Var.b = uu9Var;
                }
                obj = null;
            }
            va6 va6Var = (va6) obj;
            if (va6Var != null) {
                if (va6Var.d(k46Var)) {
                    return;
                }
                kr5.i("Cannot add the same observer with different lifecycles");
                return;
            }
            k46Var.m().a(ua6Var);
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

    public void h(xs7 xs7Var) {
        a("removeObserver");
        va6 va6Var = (va6) this.b.i(xs7Var);
        if (va6Var == null) {
            return;
        }
        va6Var.c();
        va6Var.a(false);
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
