package defpackage;

import android.os.Looper;
import java.util.Map;
public class jo7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final qz9 b = new qz9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final lw3 j;

    public jo7() {
        Object obj = k;
        this.f = obj;
        this.j = new lw3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ps.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        fpb.c(xg4.y("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(ie6 ie6Var) {
        if (ie6Var.b) {
            if (!ie6Var.e()) {
                ie6Var.a(false);
                return;
            }
            int i = ie6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            ie6Var.c = i2;
            ie6Var.a.W(this.e);
        }
    }

    public final void c(ie6 ie6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (ie6Var != null) {
                b(ie6Var);
                ie6Var = null;
            } else {
                qz9 qz9Var = this.b;
                oz9 oz9Var = new oz9(qz9Var);
                qz9Var.c.put(oz9Var, Boolean.FALSE);
                while (oz9Var.hasNext()) {
                    b((ie6) ((Map.Entry) oz9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(u76 u76Var, qx7 qx7Var) {
        Object obj;
        a("observe");
        if (u76Var.m().b != l76.a) {
            he6 he6Var = new he6(this, u76Var, qx7Var);
            qz9 qz9Var = this.b;
            nz9 h = qz9Var.h(qx7Var);
            if (h != null) {
                obj = h.b;
            } else {
                nz9 nz9Var = new nz9(qx7Var, he6Var);
                qz9Var.d++;
                nz9 nz9Var2 = qz9Var.b;
                if (nz9Var2 == null) {
                    qz9Var.a = nz9Var;
                    qz9Var.b = nz9Var;
                } else {
                    nz9Var2.c = nz9Var;
                    nz9Var.d = nz9Var2;
                    qz9Var.b = nz9Var;
                }
                obj = null;
            }
            ie6 ie6Var = (ie6) obj;
            if (ie6Var != null) {
                if (ie6Var.d(u76Var)) {
                    return;
                }
                eg6.i("Cannot add the same observer with different lifecycles");
                return;
            }
            u76Var.m().a(he6Var);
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
        ps.a().b(this.j);
    }

    public void h(qx7 qx7Var) {
        a("removeObserver");
        ie6 ie6Var = (ie6) this.b.i(qx7Var);
        if (ie6Var == null) {
            return;
        }
        ie6Var.c();
        ie6Var.a(false);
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
