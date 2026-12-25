package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class hm0 extends g3d {
    public Executor b;
    public gge c;
    public dm0 d;
    public cm0 e;
    public p70 f;
    public zl2 g;
    public gm0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public bx7 p;
    public bx7 q;
    public bx7 r;
    public bx7 s;
    public bx7 t;
    public bx7 v;
    public bx7 x;
    public bx7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(bx7 bx7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            bx7Var.i(obj);
        } else {
            bx7Var.g(obj);
        }
    }

    public final int c() {
        dm0 dm0Var = this.d;
        if (dm0Var != null) {
            return mfe.a(dm0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        bx7 bx7Var = this.x;
        if (bx7Var == null) {
            bx7Var = new bx7();
            this.x = bx7Var;
        }
        f(bx7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        bx7 bx7Var = this.t;
        if (bx7Var == null) {
            bx7Var = new bx7();
            this.t = bx7Var;
        }
        f(bx7Var, Boolean.valueOf(z));
    }
}
