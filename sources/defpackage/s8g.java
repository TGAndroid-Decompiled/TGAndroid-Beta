package defpackage;
public final class s8g extends a9g {
    public final transient int r;
    public final transient int s;
    public final a9g w;

    public s8g(a9g a9gVar, int i, int i2) {
        super((byte) 2);
        this.w = a9gVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        v9i.a(i, this.s);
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
    public final a9g subList(int i, int i2) {
        v9i.c(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
