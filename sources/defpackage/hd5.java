package defpackage;

import android.os.SystemClock;
public final class hd5 {
    public final ts7 a;
    public final fd5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public l23 h;

    public hd5(ts7 ts7Var, fd5 fd5Var) {
        this.a = ts7Var;
        this.b = fd5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
