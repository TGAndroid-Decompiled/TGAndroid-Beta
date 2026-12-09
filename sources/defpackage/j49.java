package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class j49 extends is4 {
    public final v0a b;
    public final zq3 c;
    public final AtomicBoolean d;

    public j49(v0a v0aVar) {
        super(v0aVar);
        this.b = v0aVar;
        this.c = new zq3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, iac iacVar) {
        h().a(j, i, i2, i3, iacVar);
    }

    @Override
    public final void b(z58 z58Var, int i, int i2) {
        h().b(z58Var, i, i2);
    }

    @Override
    public final int c(i93 i93Var, int i, boolean z) {
        return h().c(i93Var, i, z);
    }

    @Override
    public final void e(int i, z58 z58Var) {
        h().e(i, z58Var);
    }

    @Override
    public final int f(i93 i93Var, int i, boolean z) {
        return h().f(i93Var, i, z);
    }

    public final jac h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
