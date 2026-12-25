package defpackage;

import android.os.SystemClock;
public final class oh5 {
    public final jy7 a;
    public final mh5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public l53 h;

    public oh5(jy7 jy7Var, mh5 mh5Var) {
        this.a = jy7Var;
        this.b = mh5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
