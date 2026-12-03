package defpackage;

import android.os.Looper;
import java.util.Map;
public class sn7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final yx9 b = new yx9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final gw3 j;

    public sn7() {
        Object obj = k;
        this.f = obj;
        this.j = new gw3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ks.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        knb.g(en4.x("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(td6 td6Var) {
        if (td6Var.b) {
            if (!td6Var.e()) {
                td6Var.a(false);
                return;
            }
            int i = td6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            td6Var.c = i2;
            td6Var.a.E0(this.e);
        }
    }

    public final void c(td6 td6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (td6Var != null) {
                b(td6Var);
                td6Var = null;
            } else {
                yx9 yx9Var = this.b;
                wx9 wx9Var = new wx9(yx9Var);
                yx9Var.c.put(wx9Var, Boolean.FALSE);
                while (wx9Var.hasNext()) {
                    b((td6) ((Map.Entry) wx9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(g76 g76Var, aw7 aw7Var) {
        Object obj;
        a("observe");
        if (g76Var.m().b != x66.a) {
            sd6 sd6Var = new sd6(this, g76Var, aw7Var);
            yx9 yx9Var = this.b;
            vx9 h = yx9Var.h(aw7Var);
            if (h != null) {
                obj = h.b;
            } else {
                vx9 vx9Var = new vx9(aw7Var, sd6Var);
                yx9Var.d++;
                vx9 vx9Var2 = yx9Var.b;
                if (vx9Var2 == null) {
                    yx9Var.a = vx9Var;
                    yx9Var.b = vx9Var;
                } else {
                    vx9Var2.c = vx9Var;
                    vx9Var.d = vx9Var2;
                    yx9Var.b = vx9Var;
                }
                obj = null;
            }
            td6 td6Var = (td6) obj;
            if (td6Var != null) {
                if (td6Var.d(g76Var)) {
                    return;
                }
                pf6.i("Cannot add the same observer with different lifecycles");
                return;
            }
            g76Var.m().a(sd6Var);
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
        ks.a().b(this.j);
    }

    public void h(aw7 aw7Var) {
        a("removeObserver");
        td6 td6Var = (td6) this.b.i(aw7Var);
        if (td6Var == null) {
            return;
        }
        td6Var.c();
        td6Var.a(false);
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
