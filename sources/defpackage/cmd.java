package defpackage;
public final class cmd extends kmd {
    public final transient int r;
    public final transient int s;
    public final kmd w;

    public cmd(kmd kmdVar, int i, int i2) {
        super((byte) 2);
        this.w = kmdVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        plf.a(i, this.s);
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
    public final kmd subList(int i, int i2) {
        plf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
