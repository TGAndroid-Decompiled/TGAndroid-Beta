package defpackage;
public final class rge extends xge {
    public final transient int r;
    public final transient int s;
    public final xge w;

    public rge(xge xgeVar, int i, int i2) {
        super((byte) 5);
        this.w = xgeVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        zef.a(i, this.s);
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
    public final Object[] x() {
        return this.w.x();
    }

    @Override
    public final xge subList(int i, int i2) {
        zef.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
