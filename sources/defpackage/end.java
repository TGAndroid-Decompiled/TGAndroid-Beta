package defpackage;
public final class end extends gnd {
    public final transient int h;
    public final transient int n;
    public final gnd r;

    public end(gnd gndVar, int i, int i2) {
        super((byte) 0);
        this.r = gndVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final Object get(int i) {
        dgf.a(i, this.n);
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
    public final gnd subList(int i, int i2) {
        dgf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
