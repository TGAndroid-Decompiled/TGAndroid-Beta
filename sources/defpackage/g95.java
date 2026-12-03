package defpackage;

import android.os.SystemClock;
public final class g95 {
    public final vo7 a;
    public final e95 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public fn3 h;

    public g95(vo7 vo7Var, e95 e95Var) {
        this.a = vo7Var;
        this.b = e95Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
