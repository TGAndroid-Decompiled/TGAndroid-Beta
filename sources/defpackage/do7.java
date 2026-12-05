package defpackage;

import android.os.Looper;
import java.util.Map;
public class do7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final fz9 b = new fz9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final hw3 j;

    public do7() {
        Object obj = k;
        this.f = obj;
        this.j = new hw3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ks.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        xob.c(wx6.o("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(de6 de6Var) {
        if (de6Var.b) {
            if (!de6Var.e()) {
                de6Var.a(false);
                return;
            }
            int i = de6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            de6Var.c = i2;
            de6Var.a.C0(this.e);
        }
    }

    public final void c(de6 de6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (de6Var != null) {
                b(de6Var);
                de6Var = null;
            } else {
                fz9 fz9Var = this.b;
                dz9 dz9Var = new dz9(fz9Var);
                fz9Var.c.put(dz9Var, Boolean.FALSE);
                while (dz9Var.hasNext()) {
                    b((de6) ((Map.Entry) dz9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(p76 p76Var, jx7 jx7Var) {
        Object obj;
        a("observe");
        if (p76Var.m().b != g76.a) {
            ce6 ce6Var = new ce6(this, p76Var, jx7Var);
            fz9 fz9Var = this.b;
            cz9 h = fz9Var.h(jx7Var);
            if (h != null) {
                obj = h.b;
            } else {
                cz9 cz9Var = new cz9(jx7Var, ce6Var);
                fz9Var.d++;
                cz9 cz9Var2 = fz9Var.b;
                if (cz9Var2 == null) {
                    fz9Var.a = cz9Var;
                    fz9Var.b = cz9Var;
                } else {
                    cz9Var2.c = cz9Var;
                    cz9Var.d = cz9Var2;
                    fz9Var.b = cz9Var;
                }
                obj = null;
            }
            de6 de6Var = (de6) obj;
            if (de6Var != null) {
                if (de6Var.d(p76Var)) {
                    return;
                }
                zf6.i("Cannot add the same observer with different lifecycles");
                return;
            }
            p76Var.m().a(ce6Var);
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

    public void h(jx7 jx7Var) {
        a("removeObserver");
        de6 de6Var = (de6) this.b.i(jx7Var);
        if (de6Var == null) {
            return;
        }
        de6Var.c();
        de6Var.a(false);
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
