package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class qk0 extends lpc {
    public Executor b;
    public q1e c;
    public mk0 d;
    public lk0 e;
    public y50 f;
    public fj2 g;
    public pk0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public jo7 p;
    public jo7 q;
    public jo7 r;
    public jo7 s;
    public jo7 t;
    public jo7 v;
    public jo7 x;
    public jo7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(jo7 jo7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            jo7Var.i(obj);
        } else {
            jo7Var.g(obj);
        }
    }

    public final int c() {
        mk0 mk0Var = this.d;
        if (mk0Var != null) {
            return x0e.a(mk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        jo7 jo7Var = this.x;
        if (jo7Var == null) {
            jo7Var = new jo7();
            this.x = jo7Var;
        }
        f(jo7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        jo7 jo7Var = this.t;
        if (jo7Var == null) {
            jo7Var = new jo7();
            this.t = jo7Var;
        }
        f(jo7Var, Boolean.valueOf(z));
    }
}
