package defpackage;

import android.os.Looper;
public final class oi8 {
    public final ni8 a;
    public final l74 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public oi8(l74 l74Var, ni8 ni8Var, qub qubVar, int i, Looper looper) {
        this.b = l74Var;
        this.a = ni8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        yye.p(!this.f);
        this.f = true;
        l74 l74Var = this.b;
        if (!l74Var.a0 && l74Var.r.getThread().isAlive()) {
            l74Var.h.c(14, this).b();
            return;
        }
        bid.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
