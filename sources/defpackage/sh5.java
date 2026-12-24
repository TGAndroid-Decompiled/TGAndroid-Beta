package defpackage;

import android.os.SystemClock;
public final class sh5 {
    public final xy7 a;
    public final qh5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public n53 h;

    public sh5(xy7 xy7Var, qh5 qh5Var) {
        this.a = xy7Var;
        this.b = qh5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
