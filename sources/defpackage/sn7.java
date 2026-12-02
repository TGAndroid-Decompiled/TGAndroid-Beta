package defpackage;

import android.os.Looper;
import java.util.Map;
public class sn7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final yx9 b = new yx9();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final fw3 j;

    public sn7() {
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
        knb.g(jg4.y("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(sd6 sd6Var) {
        if (sd6Var.b) {
            if (!sd6Var.e()) {
                sd6Var.a(false);
                return;
            }
            int i = sd6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            sd6Var.c = i2;
            sd6Var.a.E0(this.e);
        }
    }

    public final void c(sd6 sd6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (sd6Var != null) {
                b(sd6Var);
                sd6Var = null;
            } else {
                yx9 yx9Var = this.b;
                wx9 wx9Var = new wx9(yx9Var);
                yx9Var.c.put(wx9Var, Boolean.FALSE);
                while (wx9Var.hasNext()) {
                    b((sd6) ((Map.Entry) wx9Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(f76 f76Var, aw7 aw7Var) {
        Object obj;
        a("observe");
        if (f76Var.m().b != w66.a) {
            rd6 rd6Var = new rd6(this, f76Var, aw7Var);
            yx9 yx9Var = this.b;
            vx9 h = yx9Var.h(aw7Var);
            if (h != null) {
                obj = h.b;
            } else {
                vx9 vx9Var = new vx9(aw7Var, rd6Var);
                yx9Var.d++;
                vx9 vx9Var2 = yx9Var.b;
                if (vx9Var2 == null) {
                    yx9Var.a = vx9Var;
                    yx9Var.b = vx9Var;
                } else {
                    vx9Var2.c = vx9Var;
                    vx9Var.d = vx9Var2;
                    yx9Var.b = vx9Var;
                }
                obj = null;
            }
            sd6 sd6Var = (sd6) obj;
            if (sd6Var != null) {
                if (sd6Var.d(f76Var)) {
                    return;
                }
                of6.i("Cannot add the same observer with different lifecycles");
                return;
            }
            f76Var.m().a(rd6Var);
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

    public void h(aw7 aw7Var) {
        a("removeObserver");
        sd6 sd6Var = (sd6) this.b.i(aw7Var);
        if (sd6Var == null) {
            return;
        }
        sd6Var.c();
        sd6Var.a(false);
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
