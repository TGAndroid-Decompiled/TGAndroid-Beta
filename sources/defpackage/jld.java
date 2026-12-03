package defpackage;
public final class jld extends lld {
    public final transient int h;
    public final transient int n;
    public final lld r;

    public jld(lld lldVar, int i, int i2) {
        super((byte) 0);
        this.r = lldVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final Object get(int i) {
        zdf.a(i, this.n);
        return this.r.get(i + this.h);
    }

    @Override
    public final int i() {
        return this.r.j() + this.h + this.n;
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
    public final lld subList(int i, int i2) {
        zdf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
