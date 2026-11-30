package defpackage;

import android.os.SystemClock;
public final class n75 {
    public final fn7 a;
    public final l75 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public tl3 h;

    public n75(fn7 fn7Var, l75 l75Var) {
        this.a = fn7Var;
        this.b = l75Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
