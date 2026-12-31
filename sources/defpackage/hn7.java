package defpackage;

import android.os.Looper;
import java.util.Map;
public class hn7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final mw9 b = new mw9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final bt3 j;

    public hn7() {
        Object obj = k;
        this.f = obj;
        this.j = new bt3(this, (byte) 26);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        lt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        une.b(zo6.o("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(dd6 dd6Var) {
        if (dd6Var.b) {
            if (!dd6Var.e()) {
                dd6Var.a(false);
                return;
            }
            int i = dd6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            dd6Var.c = i2;
            dd6Var.a.x0(this.e);
        }
    }

    public final void c(dd6 dd6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (dd6Var != null) {
                b(dd6Var);
                dd6Var = null;
            } else {
                mw9 mw9Var = this.b;
                kw9 kw9Var = new kw9(mw9Var);
                mw9Var.c.put(kw9Var, Boolean.FALSE);
                while (kw9Var.hasNext()) {
                    b((dd6) ((Map.Entry) kw9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(w66 w66Var, ow7 ow7Var) {
        Object obj;
        a("observe");
        if (w66Var.m().b != n66.a) {
            cd6 cd6Var = new cd6(this, w66Var, ow7Var);
            mw9 mw9Var = this.b;
            jw9 c = mw9Var.c(ow7Var);
            if (c != null) {
                obj = c.b;
            } else {
                jw9 jw9Var = new jw9(ow7Var, cd6Var);
                mw9Var.d++;
                jw9 jw9Var2 = mw9Var.b;
                if (jw9Var2 == null) {
                    mw9Var.a = jw9Var;
                    mw9Var.b = jw9Var;
                } else {
                    jw9Var2.c = jw9Var;
                    jw9Var.d = jw9Var2;
                    mw9Var.b = jw9Var;
                }
                obj = null;
            }
            dd6 dd6Var = (dd6) obj;
            if (dd6Var != null) {
                if (dd6Var.d(w66Var)) {
                    return;
                }
                qf6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            w66Var.m().a(cd6Var);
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
        lt.a().b(this.j);
    }

    public void h(ow7 ow7Var) {
        a("removeObserver");
        dd6 dd6Var = (dd6) this.b.g(ow7Var);
        if (dd6Var == null) {
            return;
        }
        dd6Var.c();
        dd6Var.a(false);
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
