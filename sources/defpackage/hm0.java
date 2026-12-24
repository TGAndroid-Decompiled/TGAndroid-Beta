package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class hm0 extends r4d {
    public Executor b;
    public mhe c;
    public dm0 d;
    public cm0 e;
    public p70 f;
    public bm2 g;
    public gm0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public px7 p;
    public px7 q;
    public px7 r;
    public px7 s;
    public px7 t;
    public px7 v;
    public px7 x;
    public px7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(px7 px7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            px7Var.i(obj);
        } else {
            px7Var.g(obj);
        }
    }

    public final int c() {
        dm0 dm0Var = this.d;
        if (dm0Var != null) {
            return sge.a(dm0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        px7 px7Var = this.x;
        if (px7Var == null) {
            px7Var = new px7();
            this.x = px7Var;
        }
        f(px7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        px7 px7Var = this.t;
        if (px7Var == null) {
            px7Var = new px7();
            this.t = px7Var;
        }
        f(px7Var, Boolean.valueOf(z));
    }
}
