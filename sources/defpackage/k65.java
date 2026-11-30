package defpackage;

import android.os.SystemClock;
public final class k65 {
    public final dm7 a;
    public final i65 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public rl3 h;

    public k65(dm7 dm7Var, i65 i65Var) {
        this.a = dm7Var;
        this.b = i65Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
