package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;
public class vk0 extends hvc {
    public Executor b;
    public i7e c;
    public rk0 d;
    public qk0 e;
    public e60 f;
    public a57 g;
    public uk0 h;
    public String i;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public hr7 p;
    public hr7 q;
    public hr7 r;
    public hr7 s;
    public hr7 t;
    public hr7 v;
    public hr7 x;
    public hr7 y;
    public byte j = 0;
    public boolean u = true;
    public int w = 0;

    public static void f(hr7 hr7Var, Object obj) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            hr7Var.i(obj);
        } else {
            hr7Var.g(obj);
        }
    }

    public final int c() {
        rk0 rk0Var = this.d;
        if (rk0Var != null) {
            return c6e.a(rk0Var, this.e);
        }
        return 0;
    }

    public final void d(int i) {
        hr7 hr7Var = this.x;
        if (hr7Var == null) {
            hr7Var = new hr7();
            this.x = hr7Var;
        }
        f(hr7Var, Integer.valueOf(i));
    }

    public final void e(boolean z) {
        hr7 hr7Var = this.t;
        if (hr7Var == null) {
            hr7Var = new hr7();
            this.t = hr7Var;
        }
        f(hr7Var, Boolean.valueOf(z));
    }
}
