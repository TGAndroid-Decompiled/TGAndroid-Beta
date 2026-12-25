package defpackage;
public final class j1e extends l1e {
    public final transient int h;
    public final transient int n;
    public final l1e r;

    public j1e(l1e l1eVar, int i, int i2) {
        super((byte) 0);
        this.r = l1eVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final int g() {
        return this.r.h() + this.h + this.n;
    }

    @Override
    public final Object get(int i) {
        pvf.a(i, this.n);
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
    public final l1e subList(int i, int i2) {
        pvf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
