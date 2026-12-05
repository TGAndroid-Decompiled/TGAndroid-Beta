package defpackage;

import android.os.SystemClock;
public final class o95 {
    public final gp7 a;
    public final m95 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public en3 h;

    public o95(gp7 gp7Var, m95 m95Var) {
        this.a = gp7Var;
        this.b = m95Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
