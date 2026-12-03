package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class i19 extends sr4 {
    public final iy9 b;
    public final rq3 c;
    public final AtomicBoolean d;

    public i19(iy9 iy9Var) {
        super(iy9Var);
        this.b = iy9Var;
        this.c = new rq3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u7c u7cVar) {
        h().a(j, i, i2, i3, u7cVar);
    }

    @Override
    public final void b(d38 d38Var, int i, int i2) {
        h().b(d38Var, i, i2);
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        return h().c(z83Var, i, z);
    }

    @Override
    public final void e(int i, d38 d38Var) {
        h().e(i, d38Var);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return h().f(z83Var, i, z);
    }

    public final v7c h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
