package defpackage;

import android.os.Looper;
public final class dp8 {
    public final cp8 a;
    public final y94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public dp8(y94 y94Var, cp8 cp8Var, a2c a2cVar, int i, Looper looper) {
        this.b = y94Var;
        this.a = cp8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        a7f.p(!this.f);
        this.f = true;
        y94 y94Var = this.b;
        if (!y94Var.a0 && y94Var.r.getThread().isAlive()) {
            y94Var.h.c(14, this).b();
            return;
        }
        zpd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
