package defpackage;

import android.os.SystemClock;
public final class jh5 {
    public final uy7 a;
    public final hh5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public f53 h;

    public jh5(uy7 uy7Var, hh5 hh5Var) {
        this.a = uy7Var;
        this.b = hh5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
