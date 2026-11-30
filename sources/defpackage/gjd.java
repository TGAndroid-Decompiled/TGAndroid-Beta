package defpackage;
public final class gjd extends ijd {
    public final transient int h;
    public final transient int n;
    public final ijd r;

    public gjd(ijd ijdVar, int i, int i2) {
        super((byte) 0);
        this.r = ijdVar;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final Object get(int i) {
        vbf.a(i, this.n);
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
    public final ijd subList(int i, int i2) {
        vbf.b(i, i2, this.n);
        int i3 = this.h;
        return this.r.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.n;
    }
}
