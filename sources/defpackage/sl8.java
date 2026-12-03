package defpackage;

import android.os.Looper;
public final class sl8 {
    public final rl8 a;
    public final e94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public sl8(e94 e94Var, rl8 rl8Var, wxb wxbVar, int i, Looper looper) {
        this.b = e94Var;
        this.a = rl8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        v2f.p(!this.f);
        this.f = true;
        e94 e94Var = this.b;
        if (!e94Var.a0 && e94Var.r.getThread().isAlive()) {
            e94Var.h.c(14, this).b();
            return;
        }
        amd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
