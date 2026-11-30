package defpackage;
public final class fod extends kod {
    public final transient int c;
    public final transient int d;
    public final kod e;

    public fod(kod kodVar, int i, int i2) {
        this.e = kodVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final Object get(int i) {
        n9f.a(i, this.d);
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
    public final kod subList(int i, int i2) {
        n9f.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.d;
    }
}
