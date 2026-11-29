package defpackage;

import android.os.SystemClock;
public final class f75 {
    public final ym7 a;
    public final d75 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public om3 h;

    public f75(ym7 ym7Var, d75 d75Var) {
        this.a = ym7Var;
        this.b = d75Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
