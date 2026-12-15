package defpackage;
public final class n6e extends u6e {
    public final transient int c;
    public final transient int d;
    public final u6e e;

    public n6e(u6e u6eVar, int i, int i2) {
        this.e = u6eVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final Object get(int i) {
        xgf.a(i, this.d);
        return this.e.get(i + this.c);
    }

    @Override
    public final int i() {
        return this.e.j() + this.c + this.d;
    }

    @Override
    public final int j() {
        return this.e.j() + this.c;
    }

    @Override
    public final Object[] l() {
        return this.e.l();
    }

    @Override
    public final u6e subList(int i, int i2) {
        xgf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.d;
    }
}
