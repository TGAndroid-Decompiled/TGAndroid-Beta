package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class hl0 extends h2d {
    public Executor b;
    public wee c;
    public dl0 d;
    public cl0 e;
    public p60 f;
    public o97 g;
    public gl0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public ew7 p;
    public ew7 q;
    public ew7 r;
    public ew7 s;
    public ew7 t;
    public ew7 v;
    public ew7 x;
    public ew7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(ew7 ew7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            ew7Var.i(obj);
        } else {
            ew7Var.g(obj);
        }
    }

    public final int c() {
        dl0 dl0Var = this.d;
        if (dl0Var != null) {
            return bee.a(dl0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        ew7 ew7Var = this.x;
        if (ew7Var == null) {
            ew7Var = new ew7();
            this.x = ew7Var;
        }
        f(ew7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        ew7 ew7Var = this.t;
        if (ew7Var == null) {
            ew7Var = new ew7();
            this.t = ew7Var;
        }
        f(ew7Var, Boolean.valueOf(z));
    }
}
