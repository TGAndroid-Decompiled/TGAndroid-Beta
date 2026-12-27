package defpackage;

import android.os.Looper;
import java.util.Map;
public class lx7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final gaa b = new gaa();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final u04 j;

    public lx7() {
        Object obj = k;
        this.f = obj;
        this.j = new u04(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        wt.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        dld.b(qz6.n("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(tm6 tm6Var) {
        if (tm6Var.b) {
            if (!tm6Var.e()) {
                tm6Var.a(false);
                return;
            }
            int i = tm6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            tm6Var.c = i2;
            tm6Var.a.V0(this.e);
        }
    }

    public final void c(tm6 tm6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (tm6Var != null) {
                b(tm6Var);
                tm6Var = null;
            } else {
                gaa gaaVar = this.b;
                eaa eaaVar = new eaa(gaaVar);
                gaaVar.c.put(eaaVar, Boolean.FALSE);
                while (eaaVar.hasNext()) {
                    b((tm6) ((Map.Entry) eaaVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(fg6 fg6Var, w68 w68Var) {
        Object obj;
        a("observe");
        if (fg6Var.m().b != wf6.a) {
            sm6 sm6Var = new sm6(this, fg6Var, w68Var);
            gaa gaaVar = this.b;
            daa c = gaaVar.c(w68Var);
            if (c != null) {
                obj = c.b;
            } else {
                daa daaVar = new daa(w68Var, sm6Var);
                gaaVar.d++;
                daa daaVar2 = gaaVar.b;
                if (daaVar2 == null) {
                    gaaVar.a = daaVar;
                    gaaVar.b = daaVar;
                } else {
                    daaVar2.c = daaVar;
                    daaVar.d = daaVar2;
                    gaaVar.b = daaVar;
                }
                obj = null;
            }
            tm6 tm6Var = (tm6) obj;
            if (tm6Var != null) {
                if (tm6Var.d(fg6Var)) {
                    return;
                }
                po6.j("Cannot add the same observer with different lifecycles");
                return;
            }
            fg6Var.m().a(sm6Var);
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
        wt.a().b(this.j);
    }

    public void h(w68 w68Var) {
        a("removeObserver");
        tm6 tm6Var = (tm6) this.b.g(w68Var);
        if (tm6Var == null) {
            return;
        }
        tm6Var.c();
        tm6Var.a(false);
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
