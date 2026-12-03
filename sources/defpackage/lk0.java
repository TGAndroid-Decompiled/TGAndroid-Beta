package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class lk0 extends pnc {
    public Executor b;
    public vzd c;
    public hk0 d;
    public gk0 e;
    public t50 f;
    public bj2 g;
    public kk0 h;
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
        hk0 hk0Var = this.d;
        if (hk0Var != null) {
            return dzd.a(hk0Var, this.e);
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
