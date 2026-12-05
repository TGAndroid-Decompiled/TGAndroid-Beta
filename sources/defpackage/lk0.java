package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class lk0 extends epc {
    public Executor b;
    public l1e c;
    public hk0 d;
    public gk0 e;
    public t50 f;
    public aj2 g;
    public kk0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public do7 p;
    public do7 q;
    public do7 r;
    public do7 s;
    public do7 t;
    public do7 v;
    public do7 x;
    public do7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(do7 do7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            do7Var.i(obj);
        } else {
            do7Var.g(obj);
        }
    }

    public final int c() {
        hk0 hk0Var = this.d;
        if (hk0Var != null) {
            return t0e.a(hk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        do7 do7Var = this.x;
        if (do7Var == null) {
            do7Var = new do7();
            this.x = do7Var;
        }
        f(do7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        do7 do7Var = this.t;
        if (do7Var == null) {
            do7Var = new do7();
            this.t = do7Var;
        }
        f(do7Var, Boolean.valueOf(z));
    }
}
