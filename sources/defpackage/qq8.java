package defpackage;

import android.os.Looper;
public final class qq8 {
    public final pq8 a;
    public final pa4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public qq8(pa4 pa4Var, pq8 pq8Var, dqe dqeVar, int i, Looper looper) {
        this.b = pa4Var;
        this.a = pq8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        wyh.q(!this.f);
        this.f = true;
        pa4 pa4Var = this.b;
        if (!pa4Var.d0 && pa4Var.r.getThread().isAlive()) {
            pa4Var.h.c(14, this).b();
            return;
        }
        tgg.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
