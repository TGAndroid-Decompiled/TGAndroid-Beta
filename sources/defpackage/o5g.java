package defpackage;
public final class o5g extends m6g {
    public final transient int h;
    public final transient int n;
    public final m6g r;

    public o5g(m6g m6gVar, int i, int i2) {
        super((byte) 3);
        this.r = m6gVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override
    public final Object get(int i) {
        yvf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override
    public final int h() {
        return this.r.h() + this.h;
    }

    @Override
    public final Object[] k() {
        return this.r.k();
    }

    @Override
    public final m6g subList(int i, int i2) {
        yvf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
