package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class d59 extends vs4 {
    public final v1a b;
    public final or3 c;
    public final AtomicBoolean d;

    public d59(v1a v1aVar) {
        super(v1aVar);
        this.b = v1aVar;
        this.c = new or3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, ccc cccVar) {
        h().a(j, i, i2, i3, cccVar);
    }

    @Override
    public final void b(s68 s68Var, int i, int i2) {
        h().b(s68Var, i, i2);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        return h().c(u93Var, i, z);
    }

    @Override
    public final void e(int i, s68 s68Var) {
        h().e(i, s68Var);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return h().f(u93Var, i, z);
    }

    public final dcc h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
