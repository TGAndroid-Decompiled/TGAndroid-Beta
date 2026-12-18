package defpackage;

import android.os.Looper;
import java.util.Map;
public class ew7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final a9a b = new a9a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final rz3 j;

    public ew7() {
        Object obj = k;
        this.f = obj;
        this.j = new rz3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        xs.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        wzb.b(ny6.m("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(rl6 rl6Var) {
        if (rl6Var.b) {
            if (!rl6Var.e()) {
                rl6Var.a(false);
                return;
            }
            int i = rl6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            rl6Var.c = i2;
            rl6Var.a.b1(this.e);
        }
    }

    public final void c(rl6 rl6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (rl6Var != null) {
                b(rl6Var);
                rl6Var = null;
            } else {
                a9a a9aVar = this.b;
                y8a y8aVar = new y8a(a9aVar);
                a9aVar.c.put(y8aVar, Boolean.FALSE);
                while (y8aVar.hasNext()) {
                    b((rl6) ((Map.Entry) y8aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(ef6 ef6Var, m58 m58Var) {
        Object obj;
        a("observe");
        if (ef6Var.m().b != ve6.a) {
            ql6 ql6Var = new ql6(this, ef6Var, m58Var);
            a9a a9aVar = this.b;
            x8a f = a9aVar.f(m58Var);
            if (f != null) {
                obj = f.b;
            } else {
                x8a x8aVar = new x8a(m58Var, ql6Var);
                a9aVar.d++;
                x8a x8aVar2 = a9aVar.b;
                if (x8aVar2 == null) {
                    a9aVar.a = x8aVar;
                    a9aVar.b = x8aVar;
                } else {
                    x8aVar2.c = x8aVar;
                    x8aVar.d = x8aVar2;
                    a9aVar.b = x8aVar;
                }
                obj = null;
            }
            rl6 rl6Var = (rl6) obj;
            if (rl6Var != null) {
                if (rl6Var.d(ef6Var)) {
                    return;
                }
                nn6.k("Cannot add the same observer with different lifecycles");
                return;
            }
            ef6Var.m().a(ql6Var);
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
        xs.a().b(this.j);
    }

    public void h(m58 m58Var) {
        a("removeObserver");
        rl6 rl6Var = (rl6) this.b.g(m58Var);
        if (rl6Var == null) {
            return;
        }
        rl6Var.c();
        rl6Var.a(false);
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
