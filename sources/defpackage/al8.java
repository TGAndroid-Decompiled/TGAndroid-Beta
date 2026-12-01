package defpackage;

import android.os.Looper;
public final class al8 {
    public final zk8 a;
    public final j84 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public al8(j84 j84Var, zk8 zk8Var, cxb cxbVar, int i, Looper looper) {
        this.b = j84Var;
        this.a = zk8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        x1f.p(!this.f);
        this.f = true;
        j84 j84Var = this.b;
        if (!j84Var.a0 && j84Var.r.getThread().isAlive()) {
            j84Var.h.c(14, this).b();
            return;
        }
        ald.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
