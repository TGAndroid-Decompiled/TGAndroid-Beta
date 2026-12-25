package defpackage;

import java.util.List;
public abstract class rxb extends bf3 implements kxb {
    public kxb a;
    public long b;

    @Override
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override
    public final int d(long j) {
        kxb kxbVar = this.a;
        kxbVar.getClass();
        return kxbVar.d(j - this.b);
    }

    @Override
    public final long j(int i) {
        kxb kxbVar = this.a;
        kxbVar.getClass();
        return kxbVar.j(i) + this.b;
    }

    @Override
    public final List p(long j) {
        kxb kxbVar = this.a;
        kxbVar.getClass();
        return kxbVar.p(j - this.b);
    }

    @Override
    public final int q() {
        kxb kxbVar = this.a;
        kxbVar.getClass();
        return kxbVar.q();
    }
}
