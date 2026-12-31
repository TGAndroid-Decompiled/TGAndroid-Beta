package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class el0 extends kqf {
    public Executor b;
    public i3h c;
    public al0 d;
    public zk0 e;
    public s60 f;
    public uh2 g;
    public dl0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public hn7 p;
    public hn7 q;
    public hn7 r;
    public hn7 s;
    public hn7 t;
    public hn7 v;
    public hn7 x;
    public hn7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(hn7 hn7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            hn7Var.i(obj);
        } else {
            hn7Var.g(obj);
        }
    }

    public final int c() {
        al0 al0Var = this.d;
        if (al0Var != null) {
            return a2h.a(al0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        hn7 hn7Var = this.x;
        if (hn7Var == null) {
            hn7Var = new hn7();
            this.x = hn7Var;
        }
        f(hn7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        hn7 hn7Var = this.t;
        if (hn7Var == null) {
            hn7Var = new hn7();
            this.t = hn7Var;
        }
        f(hn7Var, Boolean.valueOf(z));
    }
}
