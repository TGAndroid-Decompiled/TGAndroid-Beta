package defpackage;

import android.os.SystemClock;
public final class fd5 {
    public final or7 a;
    public final dd5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public k23 h;

    public fd5(or7 or7Var, dd5 dd5Var) {
        this.a = or7Var;
        this.b = dd5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
