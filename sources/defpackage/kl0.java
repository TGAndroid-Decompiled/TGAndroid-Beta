package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class kl0 extends hif {
    public Executor b;
    public nvg c;
    public gl0 d;
    public fl0 e;
    public x60 f;
    public gj2 g;
    public jl0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public mr7 p;
    public mr7 q;
    public mr7 r;
    public mr7 s;
    public mr7 t;
    public mr7 v;
    public mr7 x;
    public mr7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(mr7 mr7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mr7Var.i(obj);
        } else {
            mr7Var.g(obj);
        }
    }

    public final int c() {
        gl0 gl0Var = this.d;
        if (gl0Var != null) {
            return lug.a(gl0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        mr7 mr7Var = this.x;
        if (mr7Var == null) {
            mr7Var = new mr7();
            this.x = mr7Var;
        }
        f(mr7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        mr7 mr7Var = this.t;
        if (mr7Var == null) {
            mr7Var = new mr7();
            this.t = mr7Var;
        }
        f(mr7Var, Boolean.valueOf(z));
    }
}
