package defpackage;
public final class sld extends vld {
    public final transient int h;
    public final transient int n;
    public final vld r;

    public sld(vld vldVar, int i, int i2) {
        super((byte) 1);
        this.r = vldVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final Object get(int i) {
        udf.a(i, this.n);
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
    public final vld subList(int i, int i2) {
        udf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
