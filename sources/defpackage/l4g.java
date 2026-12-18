package defpackage;
public final class l4g extends j5g {
    public final transient int h;
    public final transient int n;
    public final j5g r;

    public l4g(j5g j5gVar, int i, int i2) {
        super((byte) 3);
        this.r = j5gVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final int g() {
        return this.r.j() + this.h + this.n;
    }

    @Override
    public final Object get(int i) {
        suf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override
    public final int j() {
        return this.r.j() + this.h;
    }

    @Override
    public final Object[] k() {
        return this.r.k();
    }

    @Override
    public final j5g subList(int i, int i2) {
        suf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
