package defpackage;

import android.os.Looper;
import java.util.Map;
public class dp7 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final c0a b = new c0a();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final ow3 j;

    public dp7() {
        Object obj = k;
        this.f = obj;
        this.j = new ow3(this, (byte) 23);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        vs.a().getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        xpb.d(ah4.y("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(mf6 mf6Var) {
        if (mf6Var.b) {
            if (!mf6Var.e()) {
                mf6Var.a(false);
                return;
            }
            int i = mf6Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            mf6Var.c = i2;
            mf6Var.a.W(this.e);
        }
    }

    public final void c(mf6 mf6Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (mf6Var != null) {
                b(mf6Var);
                mf6Var = null;
            } else {
                c0a c0aVar = this.b;
                a0a a0aVar = new a0a(c0aVar);
                c0aVar.c.put(a0aVar, Boolean.FALSE);
                while (a0aVar.hasNext()) {
                    b((mf6) ((Map.Entry) a0aVar.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(z86 z86Var, iy7 iy7Var) {
        Object obj;
        a("observe");
        if (z86Var.m().b != q86.a) {
            lf6 lf6Var = new lf6(this, z86Var, iy7Var);
            c0a c0aVar = this.b;
            zz9 h = c0aVar.h(iy7Var);
            if (h != null) {
                obj = h.b;
            } else {
                zz9 zz9Var = new zz9(iy7Var, lf6Var);
                c0aVar.d++;
                zz9 zz9Var2 = c0aVar.b;
                if (zz9Var2 == null) {
                    c0aVar.a = zz9Var;
                    c0aVar.b = zz9Var;
                } else {
                    zz9Var2.c = zz9Var;
                    zz9Var.d = zz9Var2;
                    c0aVar.b = zz9Var;
                }
                obj = null;
            }
            mf6 mf6Var = (mf6) obj;
            if (mf6Var != null) {
                if (mf6Var.d(z86Var)) {
                    return;
                }
                ih6.i("Cannot add the same observer with different lifecycles");
                return;
            }
            z86Var.m().a(lf6Var);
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
        vs.a().b(this.j);
    }

    public void h(iy7 iy7Var) {
        a("removeObserver");
        mf6 mf6Var = (mf6) this.b.i(iy7Var);
        if (mf6Var == null) {
            return;
        }
        mf6Var.c();
        mf6Var.a(false);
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
