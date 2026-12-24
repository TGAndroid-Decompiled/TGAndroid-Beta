package defpackage;
public final class b5e extends e5e {
    public final transient int h;
    public final transient int n;
    public final e5e r;

    public b5e(e5e e5eVar, int i, int i2) {
        super((byte) 1);
        this.r = e5eVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override
    public final Object get(int i) {
        czf.a(i, this.n);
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
    public final e5e subList(int i, int i2) {
        czf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
