package defpackage;
public final class kmf extends inf {
    public final transient int h;
    public final transient int n;
    public final inf r;

    public kmf(inf infVar, int i, int i2) {
        super((byte) 3);
        this.r = infVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final Object get(int i) {
        abf.a(i, this.n);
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
    public final inf subList(int i, int i2) {
        abf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
