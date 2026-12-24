package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class qd9 extends wx4 {
    public final aba b;
    public final lv3 c;
    public final AtomicBoolean d;

    public qd9(aba abaVar) {
        super(abaVar);
        this.b = abaVar;
        this.c = new lv3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
        h().a(j, i, i2, i3, umcVar);
    }

    @Override
    public final void b(ye8 ye8Var, int i, int i2) {
        h().b(ye8Var, i, i2);
    }

    @Override
    public final int c(ec3 ec3Var, int i, boolean z) {
        return h().c(ec3Var, i, z);
    }

    @Override
    public final void e(int i, ye8 ye8Var) {
        h().e(i, ye8Var);
    }

    @Override
    public final int f(ec3 ec3Var, int i, boolean z) {
        return h().f(ec3Var, i, z);
    }

    public final vmc h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
