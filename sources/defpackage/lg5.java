package defpackage;

import android.os.SystemClock;
public final class lg5 {
    public final mx7 a;
    public final jg5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public k43 h;

    public lg5(mx7 mx7Var, jg5 jg5Var) {
        this.a = mx7Var;
        this.b = jg5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
