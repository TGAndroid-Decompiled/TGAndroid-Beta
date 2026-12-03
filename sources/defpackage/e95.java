package defpackage;

import android.os.SystemClock;
public final class e95 {
    public final uo7 a;
    public final c95 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public en3 h;

    public e95(uo7 uo7Var, c95 c95Var) {
        this.a = uo7Var;
        this.b = c95Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
