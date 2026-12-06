package defpackage;

import android.os.SystemClock;
public final class u95 {
    public final mp7 a;
    public final s95 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public kn3 h;

    public u95(mp7 mp7Var, s95 s95Var) {
        this.a = mp7Var;
        this.b = s95Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
