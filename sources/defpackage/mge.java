package defpackage;
public final class mge extends sge {
    public final transient int r;
    public final transient int s;
    public final sge w;

    public mge(sge sgeVar, int i, int i2) {
        super((byte) 5);
        this.w = sgeVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        tef.a(i, this.s);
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
    public final sge subList(int i, int i2) {
        tef.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
