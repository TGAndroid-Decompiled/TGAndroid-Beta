package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class mk0 extends qkc {
    public Executor b;
    public fwd c;
    public ik0 d;
    public hk0 e;
    public v50 f;
    public nz6 g;
    public lk0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public vl7 p;
    public vl7 q;
    public vl7 r;
    public vl7 s;
    public vl7 t;
    public vl7 v;
    public vl7 x;
    public vl7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(vl7 vl7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            vl7Var.i(obj);
        } else {
            vl7Var.g(obj);
        }
    }

    public final int c() {
        ik0 ik0Var = this.d;
        if (ik0Var != null) {
            return xud.a(ik0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        vl7 vl7Var = this.x;
        if (vl7Var == null) {
            vl7Var = new vl7();
            this.x = vl7Var;
        }
        f(vl7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        vl7 vl7Var = this.t;
        if (vl7Var == null) {
            vl7Var = new vl7();
            this.t = vl7Var;
        }
        f(vl7Var, Boolean.valueOf(z));
    }
}
