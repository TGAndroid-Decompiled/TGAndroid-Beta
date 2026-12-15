package defpackage;

import android.os.SystemClock;
public final class qb5 {
    public final dr7 a;
    public final ob5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public f33 h;

    public qb5(dr7 dr7Var, ob5 ob5Var) {
        this.a = dr7Var;
        this.b = ob5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
