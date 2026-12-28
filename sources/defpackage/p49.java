package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class p49 extends rt4 {
    public final d1a b;
    public final es3 c;
    public final AtomicBoolean d;

    public p49(d1a d1aVar) {
        super(d1aVar);
        this.b = d1aVar;
        this.c = new es3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, zwe zweVar) {
        h().a(j, i, i2, i3, zweVar);
    }

    @Override
    public final void b(z68 z68Var, int i, int i2) {
        h().b(z68Var, i, i2);
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        return h().c(z83Var, i, z);
    }

    @Override
    public final void e(int i, z68 z68Var) {
        h().e(i, z68Var);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return h().f(z83Var, i, z);
    }

    public final axe h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
