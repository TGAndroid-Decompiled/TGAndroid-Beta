package defpackage;
public final class vce extends bde {
    public final transient int r;
    public final transient int s;
    public final bde w;

    public vce(bde bdeVar, int i, int i2) {
        super((byte) 5);
        this.w = bdeVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        yaf.a(i, this.s);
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
    public final bde subList(int i, int i2) {
        yaf.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
