package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
public final class p29 extends as4 {
    public final pz9 b;
    public final rq3 c;
    public final AtomicBoolean d;

    public p29(pz9 pz9Var) {
        super(pz9Var);
        this.b = pz9Var;
        this.c = new rq3();
        this.d = new AtomicBoolean(false);
    }

    @Override
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
        h().a(j, i, i2, i3, i9cVar);
    }

    @Override
    public final void b(l48 l48Var, int i, int i2) {
        h().b(l48Var, i, i2);
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        return h().c(y83Var, i, z);
    }

    @Override
    public final void e(int i, l48 l48Var) {
        h().e(i, l48Var);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return h().f(y83Var, i, z);
    }

    public final j9c h() {
        if (this.d.get()) {
            return this.c;
        }
        return this.b;
    }
}
