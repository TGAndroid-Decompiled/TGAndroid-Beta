package defpackage;
public final class gsf extends etf {
    public final transient int h;
    public final transient int n;
    public final etf r;

    public gsf(etf etfVar, int i, int i2) {
        super((byte) 3);
        this.r = etfVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final Object get(int i) {
        nhf.a(i, this.n);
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
    public final etf subList(int i, int i2) {
        nhf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
