package defpackage;
public final class qsd extends vsd {
    public final transient int c;
    public final transient int d;
    public final vsd e;

    public qsd(vsd vsdVar, int i, int i2) {
        this.e = vsdVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final Object get(int i) {
        bef.a(i, this.d);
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
    public final boolean l() {
        return true;
    }

    @Override
    public final Object[] m() {
        return this.e.m();
    }

    @Override
    public final vsd subList(int i, int i2) {
        bef.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.d;
    }
}
