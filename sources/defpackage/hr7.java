package defpackage;

import android.os.Looper;
import java.util.Map;
public class hr7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final h3a b = new h3a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final gx3 j;

    public hr7() {
        Object obj = k;
        this.f = obj;
        this.j = new gx3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        ws.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        cub.b(ho4.x("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(zg6 zg6Var) {
        if (zg6Var.b) {
            if (!zg6Var.e()) {
                zg6Var.a(false);
                return;
            }
            int i = zg6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            zg6Var.c = i2;
            zg6Var.a.P0(this.e);
        }
    }

    public final void c(zg6 zg6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (zg6Var != null) {
                b(zg6Var);
                zg6Var = null;
            } else {
                h3a h3aVar = this.b;
                f3a f3aVar = new f3a(h3aVar);
                h3aVar.c.put(f3aVar, Boolean.FALSE);
                while (f3aVar.hasNext()) {
                    b((zg6) ((Map.Entry) f3aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(ma6 ma6Var, p08 p08Var) {
        Object obj;
        a("observe");
        if (ma6Var.m().b != da6.a) {
            yg6 yg6Var = new yg6(this, ma6Var, p08Var);
            h3a h3aVar = this.b;
            e3a c = h3aVar.c(p08Var);
            if (c != null) {
                obj = c.b;
            } else {
                e3a e3aVar = new e3a(p08Var, yg6Var);
                h3aVar.d++;
                e3a e3aVar2 = h3aVar.b;
                if (e3aVar2 == null) {
                    h3aVar.a = e3aVar;
                    h3aVar.b = e3aVar;
                } else {
                    e3aVar2.c = e3aVar;
                    e3aVar.d = e3aVar2;
                    h3aVar.b = e3aVar;
                }
                obj = null;
            }
            zg6 zg6Var = (zg6) obj;
            if (zg6Var != null) {
                if (zg6Var.d(ma6Var)) {
                    return;
                }
                vi6.i("Cannot add the same observer with different lifecycles");
                return;
            }
            ma6Var.m().a(yg6Var);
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

    public void h(p08 p08Var) {
        a("removeObserver");
        zg6 zg6Var = (zg6) this.b.i(p08Var);
        if (zg6Var == null) {
            return;
        }
        zg6Var.c();
        zg6Var.a(false);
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
