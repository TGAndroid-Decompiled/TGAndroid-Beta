package defpackage;

import android.os.Looper;
import java.util.Map;
public class rn7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final xx9 b = new xx9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final fw3 j;

    public rn7() {
        Object obj = k;
        this.f = obj;
        this.j = new fw3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        js.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        jnb.g(ig4.y("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(rd6 rd6Var) {
        if (rd6Var.b) {
            if (!rd6Var.e()) {
                rd6Var.a(false);
                return;
            }
            int i = rd6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            rd6Var.c = i2;
            rd6Var.a.E0(this.e);
        }
    }

    public final void c(rd6 rd6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (rd6Var != null) {
                b(rd6Var);
                rd6Var = null;
            } else {
                xx9 xx9Var = this.b;
                vx9 vx9Var = new vx9(xx9Var);
                xx9Var.c.put(vx9Var, Boolean.FALSE);
                while (vx9Var.hasNext()) {
                    b((rd6) ((Map.Entry) vx9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(e76 e76Var, zv7 zv7Var) {
        Object obj;
        a("observe");
        if (e76Var.m().b != v66.a) {
            qd6 qd6Var = new qd6(this, e76Var, zv7Var);
            xx9 xx9Var = this.b;
            ux9 h = xx9Var.h(zv7Var);
            if (h != null) {
                obj = h.b;
            } else {
                ux9 ux9Var = new ux9(zv7Var, qd6Var);
                xx9Var.d++;
                ux9 ux9Var2 = xx9Var.b;
                if (ux9Var2 == null) {
                    xx9Var.a = ux9Var;
                    xx9Var.b = ux9Var;
                } else {
                    ux9Var2.c = ux9Var;
                    ux9Var.d = ux9Var2;
                    xx9Var.b = ux9Var;
                }
                obj = null;
            }
            rd6 rd6Var = (rd6) obj;
            if (rd6Var != null) {
                if (rd6Var.d(e76Var)) {
                    return;
                }
                nf6.i("Cannot add the same observer with different lifecycles");
                return;
            }
            e76Var.m().a(qd6Var);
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
        js.a().b(this.j);
    }

    public void h(zv7 zv7Var) {
        a("removeObserver");
        rd6 rd6Var = (rd6) this.b.i(zv7Var);
        if (rd6Var == null) {
            return;
        }
        rd6Var.c();
        rd6Var.a(false);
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
