package defpackage;

import android.os.Looper;
public final class aw8 {
    public final zv8 a;
    public final fd4 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public aw8(fd4 fd4Var, zv8 zv8Var, uac uacVar, int i, Looper looper) {
        this.b = fd4Var;
        this.a = zv8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        nif.q(!this.f);
        this.f = true;
        fd4 fd4Var = this.b;
        if (!fd4Var.d0 && fd4Var.r.getThread().isAlive()) {
            fd4Var.h.c(14, this).b();
            return;
        }
        v0e.g("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
