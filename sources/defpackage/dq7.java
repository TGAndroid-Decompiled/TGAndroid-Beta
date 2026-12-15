package defpackage;

import android.os.Looper;
import java.util.Map;
public class dq7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final m1a b = new m1a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final ex3 j;

    public dq7() {
        Object obj = k;
        this.f = obj;
        this.j = new ex3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        trb.b(jo4.x("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(lg6 lg6Var) {
        if (lg6Var.b) {
            if (!lg6Var.e()) {
                lg6Var.a(false);
                return;
            }
            int i = lg6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            lg6Var.c = i2;
            lg6Var.a.A2(this.e);
        }
    }

    public final void c(lg6 lg6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (lg6Var != null) {
                b(lg6Var);
                lg6Var = null;
            } else {
                m1a m1aVar = this.b;
                k1a k1aVar = new k1a(m1aVar);
                m1aVar.c.put(k1aVar, Boolean.FALSE);
                while (k1aVar.hasNext()) {
                    b((lg6) ((Map.Entry) k1aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(y96 y96Var, jz7 jz7Var) {
        Object obj;
        a("observe");
        if (y96Var.m().b != p96.a) {
            kg6 kg6Var = new kg6(this, y96Var, jz7Var);
            m1a m1aVar = this.b;
            j1a h = m1aVar.h(jz7Var);
            if (h != null) {
                obj = h.b;
            } else {
                j1a j1aVar = new j1a(jz7Var, kg6Var);
                m1aVar.d++;
                j1a j1aVar2 = m1aVar.b;
                if (j1aVar2 == null) {
                    m1aVar.a = j1aVar;
                    m1aVar.b = j1aVar;
                } else {
                    j1aVar2.c = j1aVar;
                    j1aVar.d = j1aVar2;
                    m1aVar.b = j1aVar;
                }
                obj = null;
            }
            lg6 lg6Var = (lg6) obj;
            if (lg6Var != null) {
                if (lg6Var.d(y96Var)) {
                    return;
                }
                hi6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            y96Var.m().a(kg6Var);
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
        ws.a().b(this.j);
    }

    public void h(jz7 jz7Var) {
        a("removeObserver");
        lg6 lg6Var = (lg6) this.b.i(jz7Var);
        if (lg6Var == null) {
            return;
        }
        lg6Var.c();
        lg6Var.a(false);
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
