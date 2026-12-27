package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class md9 extends qx4 {
    public final saa b;
    public final fv3 c;
    public final AtomicBoolean d;

    public md9(saa saaVar) {
        super(saaVar);
        this.b = saaVar;
        this.c = new fv3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, y5e y5eVar) {
        h().a(j, i, i2, i3, y5eVar);
    }

    @Override
    public final void b(te8 te8Var, int i, int i2) {
        h().b(te8Var, i, i2);
    }

    @Override
    public final int c(wb3 wb3Var, int i, boolean z) {
        return h().c(wb3Var, i, z);
    }

    @Override
    public final void e(int i, te8 te8Var) {
        h().e(i, te8Var);
    }

    @Override
    public final int f(wb3 wb3Var, int i, boolean z) {
        return h().f(wb3Var, i, z);
    }

    public final z5e h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
