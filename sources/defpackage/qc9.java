package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class qc9 extends ux4 {
    public final aaa b;
    public final jv3 c;
    public final AtomicBoolean d;

    public qc9(aaa aaaVar) {
        super(aaaVar);
        this.b = aaaVar;
        this.c = new jv3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, klc klcVar) {
        h().a(j, i, i2, i3, klcVar);
    }

    @Override
    public final void b(yd8 yd8Var, int i, int i2) {
        h().b(yd8Var, i, i2);
    }

    @Override
    public final int c(cc3 cc3Var, int i, boolean z) {
        return h().c(cc3Var, i, z);
    }

    @Override
    public final void e(int i, yd8 yd8Var) {
        h().e(i, yd8Var);
    }

    @Override
    public final int f(cc3 cc3Var, int i, boolean z) {
        return h().f(cc3Var, i, z);
    }

    public final llc h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
