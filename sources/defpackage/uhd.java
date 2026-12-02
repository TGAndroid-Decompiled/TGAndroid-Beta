package defpackage;
public final class uhd extends cid {
    public final transient int r;
    public final transient int s;
    public final cid w;

    public uhd(cid cidVar, int i, int i2) {
        super((byte) 2);
        this.w = cidVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        cgf.a(i, this.s);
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
    public final cid subList(int i, int i2) {
        cgf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
