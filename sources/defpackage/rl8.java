package defpackage;

import android.os.Looper;
public final class rl8 {
    public final ql8 a;
    public final d94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public rl8(d94 d94Var, ql8 ql8Var, wxb wxbVar, int i, Looper looper) {
        this.b = d94Var;
        this.a = ql8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        v2f.p(!this.f);
        this.f = true;
        d94 d94Var = this.b;
        if (!d94Var.a0 && d94Var.r.getThread().isAlive()) {
            d94Var.h.c(14, this).b();
            return;
        }
        amd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
