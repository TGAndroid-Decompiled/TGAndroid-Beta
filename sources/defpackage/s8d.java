package defpackage;
public final class s8d extends t8d {
    public final transient int r;
    public final transient int s;
    public final t8d w;

    public s8d(t8d t8dVar, int i, int i2) {
        super((byte) 0);
        this.w = t8dVar;
        this.r = i;
        this.s = i2;
    }

    @Override
    public final Object get(int i) {
        c8f.a(i, this.s);
        return this.w.get(i + this.r);
    }

    @Override
    public final int i() {
        return this.w.j() + this.r + this.s;
    }

    @Override
    public final int j() {
        return this.w.j() + this.r;
    }

    @Override
    public final Object[] k() {
        return this.w.k();
    }

    @Override
    public final int size() {
        return this.s;
    }

    @Override
    public final t8d subList(int i, int i2) {
        c8f.b(i, i2, this.s);
        int i3 = this.r;
        return this.w.subList(i + i3, i2 + i3);
    }
}
