package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class h69 extends st4 {
    public final w2a b;
    public final fs3 c;
    public final AtomicBoolean d;

    public h69(w2a w2aVar) {
        super(w2aVar);
        this.b = w2aVar;
        this.c = new fs3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, d0f d0fVar) {
        h().a(j, i, i2, i3, d0fVar);
    }

    @Override
    public final void b(r88 r88Var, int i, int i2) {
        h().b(r88Var, i, i2);
    }

    @Override
    public final int c(a93 a93Var, int i, boolean z) {
        return h().c(a93Var, i, z);
    }

    @Override
    public final void e(int i, r88 r88Var) {
        h().e(i, r88Var);
    }

    @Override
    public final int f(a93 a93Var, int i, boolean z) {
        return h().f(a93Var, i, z);
    }

    public final e0f h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
