package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class kk0 extends onc {
    public Executor b;
    public vzd c;
    public gk0 d;
    public fk0 e;
    public s50 f;
    public aj2 g;
    public jk0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public rn7 p;
    public rn7 q;
    public rn7 r;
    public rn7 s;
    public rn7 t;
    public rn7 v;
    public rn7 x;
    public rn7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(rn7 rn7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            rn7Var.i(obj);
        } else {
            rn7Var.g(obj);
        }
    }

    public final int c() {
        gk0 gk0Var = this.d;
        if (gk0Var != null) {
            return dzd.a(gk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        rn7 rn7Var = this.x;
        if (rn7Var == null) {
            rn7Var = new rn7();
            this.x = rn7Var;
        }
        f(rn7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        rn7 rn7Var = this.t;
        if (rn7Var == null) {
            rn7Var = new rn7();
            this.t = rn7Var;
        }
        f(rn7Var, Boolean.valueOf(z));
    }
}
