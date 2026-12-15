package defpackage;

import android.os.SystemClock;
public final class tb5 {
    public final hr7 a;
    public final rb5 b;
    public final long c = SystemClock.uptimeMillis();
    public boolean d;
    public boolean e;
    public boolean f;
    public Runnable g;
    public f33 h;

    public tb5(hr7 hr7Var, rb5 rb5Var) {
        this.a = hr7Var;
        this.b = rb5Var;
    }

    public final boolean a() {
        if (SystemClock.uptimeMillis() - this.c < 700) {
            return true;
        }
        return false;
    }
}
