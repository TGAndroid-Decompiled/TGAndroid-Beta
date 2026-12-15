package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class a59 extends ts4 {
    public final s1a b;
    public final mr3 c;
    public final AtomicBoolean d;

    public a59(s1a s1aVar) {
        super(s1aVar);
        this.b = s1aVar;
        this.c = new mr3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, vbc vbcVar) {
        h().a(j, i, i2, i3, vbcVar);
    }

    @Override
    public final void b(p68 p68Var, int i, int i2) {
        h().b(p68Var, i, i2);
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        return h().c(u93Var, i, z);
    }

    @Override
    public final void e(int i, p68 p68Var) {
        h().e(i, p68Var);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return h().f(u93Var, i, z);
    }

    public final wbc h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
