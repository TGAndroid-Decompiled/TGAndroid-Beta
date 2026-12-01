package defpackage;

import android.os.SystemClock;
public final class l85 {
    public final fo7 a;
    public final j85 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public lm3 h;

    public l85(fo7 fo7Var, j85 j85Var) {
        this.a = fo7Var;
        this.b = j85Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
