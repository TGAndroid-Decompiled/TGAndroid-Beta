package defpackage;
public final class pmd extends vmd {
    public final transient int r;
    public final transient int s;
    public final vmd w;

    public pmd(vmd vmdVar, int i, int i2) {
        super((byte) 3);
        this.w = vmdVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        jkf.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override
    public final Object[] r() {
        return this.w.r();
    }

    @Override
    public final int s() {
        return this.w.s() + this.r;
    }

    @Override
    public final int size() {
        return this.s;
    }

    @Override
    public final int t() {
        return this.w.s() + this.r + this.s;
    }

    @Override
    public final vmd subList(int i, int i2) {
        jkf.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
