package defpackage;

import android.os.SystemClock;
public final class cc5 {
    public final ls7 a;
    public final ac5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public d33 h;

    public cc5(ls7 ls7Var, ac5 ac5Var) {
        this.a = ls7Var;
        this.b = ac5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
