package defpackage;
public final class e0e extends g0e {
    public final transient int h;
    public final transient int n;
    public final g0e r;

    public e0e(g0e g0eVar, int i, int i2) {
        super((byte) 0);
        this.r = g0eVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final int g() {
        return this.r.j() + this.h + this.n;
    }

    @Override
    public final Object get(int i) {
        juf.a(i, this.n);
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
    public final g0e subList(int i, int i2) {
        juf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
