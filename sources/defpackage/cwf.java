package defpackage;
public final class cwf extends jyf {
    public final transient int h;
    public final transient int n;
    public final jyf r;

    public cwf(jyf jyfVar, int i, int i2) {
        super((byte) 2);
        this.r = jyfVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override
    public final Object get(int i) {
        qtf.a(i, this.n);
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
    public final jyf subList(int i, int i2) {
        qtf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
