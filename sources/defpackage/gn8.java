package defpackage;

import android.os.Looper;
public final class gn8 {
    public final fn8 a;
    public final h94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public gn8(h94 h94Var, fn8 fn8Var, uzb uzbVar, int i, Looper looper) {
        this.b = h94Var;
        this.a = fn8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        u4f.p(!this.f);
        this.f = true;
        h94 h94Var = this.b;
        if (!h94Var.a0 && h94Var.r.getThread().isAlive()) {
            h94Var.h.c(14, this).b();
            return;
        }
        vnd.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
