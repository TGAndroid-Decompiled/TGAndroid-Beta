package defpackage;

import android.os.SystemClock;
public final class sb5 {
    public final gr7 a;
    public final qb5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public f33 h;

    public sb5(gr7 gr7Var, qb5 qb5Var) {
        this.a = gr7Var;
        this.b = qb5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
