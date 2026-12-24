package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class a79 extends ws4 {
    public final r3a b;
    public final sr3 c;
    public final AtomicBoolean d;

    public a79(r3a r3aVar) {
        super(r3aVar);
        this.b = r3aVar;
        this.c = new sr3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, vec vecVar) {
        h().a(j, i, i2, i3, vecVar);
    }

    @Override
    public final void b(m88 m88Var, int i, int i2) {
        h().b(m88Var, i, i2);
    }

    @Override
    public final int c(p93 p93Var, int i, boolean z) {
        return h().c(p93Var, i, z);
    }

    @Override
    public final void e(int i, m88 m88Var) {
        h().e(i, m88Var);
    }

    @Override
    public final int f(p93 p93Var, int i, boolean z) {
        return h().f(p93Var, i, z);
    }

    public final wec h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
