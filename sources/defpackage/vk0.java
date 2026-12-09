package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class vk0 extends fqc {
    public Executor b;
    public j2e c;
    public rk0 d;
    public qk0 e;
    public d60 f;
    public jj2 g;
    public uk0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public qp7 p;
    public qp7 q;
    public qp7 r;
    public qp7 s;
    public qp7 t;
    public qp7 v;
    public qp7 x;
    public qp7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(qp7 qp7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            qp7Var.i(obj);
        } else {
            qp7Var.g(obj);
        }
    }

    public final int c() {
        rk0 rk0Var = this.d;
        if (rk0Var != null) {
            return q1e.a(rk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        qp7 qp7Var = this.x;
        if (qp7Var == null) {
            qp7Var = new qp7();
            this.x = qp7Var;
        }
        f(qp7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        qp7 qp7Var = this.t;
        if (qp7Var == null) {
            qp7Var = new qp7();
            this.t = qp7Var;
        }
        f(qp7Var, Boolean.valueOf(z));
    }
}
