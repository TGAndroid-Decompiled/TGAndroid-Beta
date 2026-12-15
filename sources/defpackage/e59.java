package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class e59 extends ws4 {
    public final w1a b;
    public final pr3 c;
    public final AtomicBoolean d;

    public e59(w1a w1aVar) {
        super(w1aVar);
        this.b = w1aVar;
        this.c = new pr3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, ecc eccVar) {
        h().a(j, i, i2, i3, eccVar);
    }

    @Override
    public final void b(t68 t68Var, int i, int i2) {
        h().b(t68Var, i, i2);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        return h().c(u93Var, i, z);
    }

    @Override
    public final void e(int i, t68 t68Var) {
        h().e(i, t68Var);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return h().f(u93Var, i, z);
    }

    public final fcc h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
