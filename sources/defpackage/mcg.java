package defpackage;
public final class mcg extends ucg {
    public final transient int r;
    public final transient int s;
    public final ucg w;

    public mcg(ucg ucgVar, int i, int i2) {
        super((byte) 2);
        this.w = ucgVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        ndi.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override
    public final int q() {
        return this.w.s() + this.r + this.s;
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
    public final Object[] v() {
        return this.w.v();
    }

    @Override
    public final ucg subList(int i, int i2) {
        ndi.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
