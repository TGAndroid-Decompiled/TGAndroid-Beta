package defpackage;

import android.os.Looper;
public final class no8 {
    public final mo8 a;
    public final l94 b;
    public byte c;
    public Object d;
    public final Looper e;
    public boolean f;

    public no8(l94 l94Var, mo8 mo8Var, o0c o0cVar, int i, Looper looper) {
        this.b = l94Var;
        this.a = mo8Var;
        this.e = looper;
    }

    public final synchronized void a(boolean z) {
        notifyAll();
    }

    public final void b() {
        p5f.p(!this.f);
        this.f = true;
        l94 l94Var = this.b;
        if (!l94Var.a0 && l94Var.r.getThread().isAlive()) {
            l94Var.h.c(14, this).b();
            return;
        }
        ood.f("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        a(false);
    }
}
