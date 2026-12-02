package defpackage;

import android.os.SystemClock;
public final class f95 {
    public final vo7 a;
    public final d95 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public en3 h;

    public f95(vo7 vo7Var, d95 d95Var) {
        this.a = vo7Var;
        this.b = d95Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
