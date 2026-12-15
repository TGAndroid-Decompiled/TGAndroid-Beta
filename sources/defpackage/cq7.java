package defpackage;

import android.os.Looper;
import java.util.Map;
public class cq7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final l1a b = new l1a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final dx3 j;

    public cq7() {
        Object obj = k;
        this.f = obj;
        this.j = new dx3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        prb.b(io4.x("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(kg6 kg6Var) {
        if (kg6Var.b) {
            if (!kg6Var.e()) {
                kg6Var.a(false);
                return;
            }
            int i = kg6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            kg6Var.c = i2;
            kg6Var.a.A2(this.e);
        }
    }

    public final void c(kg6 kg6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (kg6Var != null) {
                b(kg6Var);
                kg6Var = null;
            } else {
                l1a l1aVar = this.b;
                j1a j1aVar = new j1a(l1aVar);
                l1aVar.c.put(j1aVar, Boolean.FALSE);
                while (j1aVar.hasNext()) {
                    b((kg6) ((Map.Entry) j1aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(x96 x96Var, iz7 iz7Var) {
        Object obj;
        a("observe");
        if (x96Var.m().b != o96.a) {
            jg6 jg6Var = new jg6(this, x96Var, iz7Var);
            l1a l1aVar = this.b;
            i1a h = l1aVar.h(iz7Var);
            if (h != null) {
                obj = h.b;
            } else {
                i1a i1aVar = new i1a(iz7Var, jg6Var);
                l1aVar.d++;
                i1a i1aVar2 = l1aVar.b;
                if (i1aVar2 == null) {
                    l1aVar.a = i1aVar;
                    l1aVar.b = i1aVar;
                } else {
                    i1aVar2.c = i1aVar;
                    i1aVar.d = i1aVar2;
                    l1aVar.b = i1aVar;
                }
                obj = null;
            }
            kg6 kg6Var = (kg6) obj;
            if (kg6Var != null) {
                if (kg6Var.d(x96Var)) {
                    return;
                }
                gi6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            x96Var.m().a(jg6Var);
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

    public void h(iz7 iz7Var) {
        a("removeObserver");
        kg6 kg6Var = (kg6) this.b.i(iz7Var);
        if (kg6Var == null) {
            return;
        }
        kg6Var.c();
        kg6Var.a(false);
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
