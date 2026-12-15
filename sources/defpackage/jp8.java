package defpackage;

import android.os.Looper;
public final class jp8 {
    public final ip8 a;
    public final ba4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public jp8(ba4 ba4Var, ip8 ip8Var, l2c l2cVar, int i, Looper looper) {
        this.b = ba4Var;
        this.a = ip8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        o7f.p(!this.f);
        this.f = true;
        ba4 ba4Var = this.b;
        if (!ba4Var.a0 && ba4Var.r.getThread().isAlive()) {
            ba4Var.h.c(14, this).b();
            return;
        }
        nqd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
