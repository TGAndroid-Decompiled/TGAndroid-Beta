package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class mj0 extends mlc {
    public Executor b;
    public mxd c;
    public ij0 d;
    public hj0 e;
    public v40 f;
    public uh2 g;
    public lj0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public cm7 p;
    public cm7 q;
    public cm7 r;
    public cm7 s;
    public cm7 t;
    public cm7 v;
    public cm7 x;
    public cm7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(cm7 cm7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            cm7Var.i(obj);
        } else {
            cm7Var.g(obj);
        }
    }

    public final int c() {
        ij0 ij0Var = this.d;
        if (ij0Var != null) {
            return axd.a(ij0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        cm7 cm7Var = this.x;
        if (cm7Var == null) {
            cm7Var = new cm7();
            this.x = cm7Var;
        }
        f(cm7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        cm7 cm7Var = this.t;
        if (cm7Var == null) {
            cm7Var = new cm7();
            this.t = cm7Var;
        }
        f(cm7Var, Boolean.valueOf(z));
    }
}
