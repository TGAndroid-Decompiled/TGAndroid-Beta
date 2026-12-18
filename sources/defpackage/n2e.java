package defpackage;
public final class n2e extends q2e {
    public final transient int h;
    public final transient int n;
    public final q2e r;

    public n2e(q2e q2eVar, int i, int i2) {
        super((byte) 1);
        this.r = q2eVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final int g() {
        return this.r.j() + this.h + this.n;
    }

    @Override
    public final Object get(int i) {
        pwf.a(i, this.n);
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
    public final q2e subList(int i, int i2) {
        pwf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
