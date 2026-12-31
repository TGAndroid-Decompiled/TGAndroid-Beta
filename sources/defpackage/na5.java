package defpackage;

import android.os.SystemClock;
public final class na5 {
    public final no7 a;
    public final la5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public w03 h;

    public na5(no7 no7Var, la5 la5Var) {
        this.a = no7Var;
        this.b = la5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
