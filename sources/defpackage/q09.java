package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class q09 extends yq4 {
    public final rx9 b;
    public final wp3 c;
    public final AtomicBoolean d;

    public q09(rx9 rx9Var) {
        super(rx9Var);
        this.b = rx9Var;
        this.c = new wp3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, z6c z6cVar) {
        h().a(j, i, i2, i3, z6cVar);
    }

    @Override
    public final void b(m28 m28Var, int i, int i2) {
        h().b(m28Var, i, i2);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        return h().c(f83Var, i, z);
    }

    @Override
    public final void e(int i, m28 m28Var) {
        h().e(i, m28Var);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return h().f(f83Var, i, z);
    }

    public final a7c h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
