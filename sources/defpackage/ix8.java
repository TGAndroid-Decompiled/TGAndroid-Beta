package defpackage;

import android.os.Looper;
public final class ix8 {
    public final hx8 a;
    public final de4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public ix8(de4 de4Var, hx8 hx8Var, awd awdVar, int i, Looper looper) {
        this.b = de4Var;
        this.a = hx8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        i4h.q(!this.f);
        this.f = true;
        de4 de4Var = this.b;
        if (!de4Var.d0 && de4Var.r.getThread().isAlive()) {
            de4Var.h.c(14, this).b();
            return;
        }
        rmf.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
