package defpackage;

import android.os.Looper;
public final class nx8 {
    public final mx8 a;
    public final ke4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public nx8(ke4 ke4Var, mx8 mx8Var, wcc wccVar, int i, Looper looper) {
        this.b = ke4Var;
        this.a = mx8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        alf.q(!this.f);
        this.f = true;
        ke4 ke4Var = this.b;
        if (!ke4Var.d0 && ke4Var.r.getThread().isAlive()) {
            ke4Var.h.c(14, this).b();
            return;
        }
        j3e.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
