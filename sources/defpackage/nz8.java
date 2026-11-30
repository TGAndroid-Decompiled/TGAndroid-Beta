package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class nz8 extends bq4 {
    public final pw9 b;
    public final cp3 c;
    public final AtomicBoolean d;

    public nz8(pw9 pw9Var) {
        super(pw9Var);
        this.b = pw9Var;
        this.c = new cp3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, u5c u5cVar) {
        h().a(j, i, i2, i3, u5cVar);
    }

    @Override
    public final void b(i18 i18Var, int i, int i2) {
        h().b(i18Var, i, i2);
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        return h().c(l73Var, i, z);
    }

    @Override
    public final void e(int i, i18 i18Var) {
        h().e(i, i18Var);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return h().f(l73Var, i, z);
    }

    public final v5c h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
