package defpackage;
public final class qpd extends tpd {
    public final transient int h;
    public final transient int n;
    public final tpd r;

    public qpd(tpd tpdVar, int i, int i2) {
        super((byte) 1);
        this.r = tpdVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final Object get(int i) {
        oif.b(i, this.n);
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
    public final tpd subList(int i, int i2) {
        oif.d(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
