package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class kl0 extends kef {
    public Executor b;
    public yrg c;
    public gl0 d;
    public fl0 e;
    public x60 f;
    public fj2 g;
    public jl0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public hq7 p;
    public hq7 q;
    public hq7 r;
    public hq7 s;
    public hq7 t;
    public hq7 v;
    public hq7 x;
    public hq7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(hq7 hq7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            hq7Var.i(obj);
        } else {
            hq7Var.g(obj);
        }
    }

    public final int c() {
        gl0 gl0Var = this.d;
        if (gl0Var != null) {
            return rqg.a(gl0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        hq7 hq7Var = this.x;
        if (hq7Var == null) {
            hq7Var = new hq7();
            this.x = hq7Var;
        }
        f(hq7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        hq7 hq7Var = this.t;
        if (hq7Var == null) {
            hq7Var = new hq7();
            this.t = hq7Var;
        }
        f(hq7Var, Boolean.valueOf(z));
    }
}
