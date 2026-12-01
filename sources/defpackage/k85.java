package defpackage;

import android.os.SystemClock;
public final class k85 {
    public final eo7 a;
    public final i85 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public lm3 h;

    public k85(eo7 eo7Var, i85 i85Var) {
        this.a = eo7Var;
        this.b = i85Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
