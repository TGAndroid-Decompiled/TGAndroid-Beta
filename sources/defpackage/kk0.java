package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class kk0 extends pnc {
    public Executor b;
    public wzd c;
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
    public sn7 p;
    public sn7 q;
    public sn7 r;
    public sn7 s;
    public sn7 t;
    public sn7 v;
    public sn7 x;
    public sn7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(sn7 sn7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            sn7Var.i(obj);
        } else {
            sn7Var.g(obj);
        }
    }

    public final int c() {
        gk0 gk0Var = this.d;
        if (gk0Var != null) {
            return ezd.a(gk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        sn7 sn7Var = this.x;
        if (sn7Var == null) {
            sn7Var = new sn7();
            this.x = sn7Var;
        }
        f(sn7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        sn7 sn7Var = this.t;
        if (sn7Var == null) {
            sn7Var = new sn7();
            this.t = sn7Var;
        }
        f(sn7Var, Boolean.valueOf(z));
    }
}
