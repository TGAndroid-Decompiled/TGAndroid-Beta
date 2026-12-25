package defpackage;

import android.os.Looper;
public final class nw8 {
    public final mw8 a;
    public final ie4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public nw8(ie4 ie4Var, mw8 mw8Var, lbc lbcVar, int i, Looper looper) {
        this.b = ie4Var;
        this.a = mw8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        tjf.q(!this.f);
        this.f = true;
        ie4 ie4Var = this.b;
        if (!ie4Var.d0 && ie4Var.r.getThread().isAlive()) {
            ie4Var.h.c(14, this).b();
            return;
        }
        b2e.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
