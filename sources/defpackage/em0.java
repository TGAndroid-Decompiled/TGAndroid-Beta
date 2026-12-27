package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class em0 extends xne {
    public Executor b;
    public v0g c;
    public am0 d;
    public zl0 e;
    public n70 f;
    public sl2 g;
    public dm0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public lx7 p;
    public lx7 q;
    public lx7 r;
    public lx7 s;
    public lx7 t;
    public lx7 v;
    public lx7 x;
    public lx7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(lx7 lx7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            lx7Var.i(obj);
        } else {
            lx7Var.g(obj);
        }
    }

    public final int c() {
        am0 am0Var = this.d;
        if (am0Var != null) {
            return b0g.a(am0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        lx7 lx7Var = this.x;
        if (lx7Var == null) {
            lx7Var = new lx7();
            this.x = lx7Var;
        }
        f(lx7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        lx7 lx7Var = this.t;
        if (lx7Var == null) {
            lx7Var = new lx7();
            this.t = lx7Var;
        }
        f(lx7Var, Boolean.valueOf(z));
    }
}
