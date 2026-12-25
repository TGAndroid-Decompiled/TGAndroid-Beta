package defpackage;

import android.os.Looper;
import java.util.Map;
public class bx7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final o9a b = new o9a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final x04 j;

    public bx7() {
        Object obj = k;
        this.f = obj;
        this.j = new x04(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        yt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        qac.g(jz6.n("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(xm6 xm6Var) {
        if (xm6Var.b) {
            if (!xm6Var.e()) {
                xm6Var.a(false);
                return;
            }
            int i = xm6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            xm6Var.c = i2;
            xm6Var.a.j1(this.e);
        }
    }

    public final void c(xm6 xm6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (xm6Var != null) {
                b(xm6Var);
                xm6Var = null;
            } else {
                o9a o9aVar = this.b;
                m9a m9aVar = new m9a(o9aVar);
                o9aVar.c.put(m9aVar, Boolean.FALSE);
                while (m9aVar.hasNext()) {
                    b((xm6) ((Map.Entry) m9aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(kg6 kg6Var, n68 n68Var) {
        Object obj;
        a("observe");
        if (kg6Var.m().b != bg6.a) {
            wm6 wm6Var = new wm6(this, kg6Var, n68Var);
            o9a o9aVar = this.b;
            l9a c = o9aVar.c(n68Var);
            if (c != null) {
                obj = c.b;
            } else {
                l9a l9aVar = new l9a(n68Var, wm6Var);
                o9aVar.d++;
                l9a l9aVar2 = o9aVar.b;
                if (l9aVar2 == null) {
                    o9aVar.a = l9aVar;
                    o9aVar.b = l9aVar;
                } else {
                    l9aVar2.c = l9aVar;
                    l9aVar.d = l9aVar2;
                    o9aVar.b = l9aVar;
                }
                obj = null;
            }
            xm6 xm6Var = (xm6) obj;
            if (xm6Var != null) {
                if (xm6Var.d(kg6Var)) {
                    return;
                }
                to6.k("Cannot add the same observer with different lifecycles");
                return;
            }
            kg6Var.m().a(wm6Var);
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
        yt.a().b(this.j);
    }

    public void h(n68 n68Var) {
        a("removeObserver");
        xm6 xm6Var = (xm6) this.b.g(n68Var);
        if (xm6Var == null) {
            return;
        }
        xm6Var.c();
        xm6Var.a(false);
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
