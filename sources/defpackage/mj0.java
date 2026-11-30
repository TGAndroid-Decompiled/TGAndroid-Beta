package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class mj0 extends ekc {
    public Executor b;
    public ovd c;
    public ij0 d;
    public hj0 e;
    public v40 f;
    public th2 g;
    public lj0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public al7 p;
    public al7 q;
    public al7 r;
    public al7 s;
    public al7 t;
    public al7 v;
    public al7 x;
    public al7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(al7 al7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            al7Var.i(obj);
        } else {
            al7Var.g(obj);
        }
    }

    public final int c() {
        ij0 ij0Var = this.d;
        if (ij0Var != null) {
            return kud.a(ij0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        al7 al7Var = this.x;
        if (al7Var == null) {
            al7Var = new al7();
            this.x = al7Var;
        }
        f(al7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        al7 al7Var = this.t;
        if (al7Var == null) {
            al7Var = new al7();
            this.t = al7Var;
        }
        f(al7Var, Boolean.valueOf(z));
    }
}
