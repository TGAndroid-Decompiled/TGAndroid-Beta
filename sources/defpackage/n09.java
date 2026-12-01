package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class n09 extends xq4 {
    public final ox9 b;
    public final vp3 c;
    public final AtomicBoolean d;

    public n09(ox9 ox9Var) {
        super(ox9Var);
        this.b = ox9Var;
        this.c = new vp3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, w6c w6cVar) {
        h().a(j, i, i2, i3, w6cVar);
    }

    @Override
    public final void b(j28 j28Var, int i, int i2) {
        h().b(j28Var, i, i2);
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        return h().c(f83Var, i, z);
    }

    @Override
    public final void e(int i, j28 j28Var) {
        h().e(i, j28Var);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return h().f(f83Var, i, z);
    }

    public final x6c h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
