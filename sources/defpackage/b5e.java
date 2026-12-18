package defpackage;
public final class b5e extends g5e {
    public final transient int c;
    public final transient int d;
    public final g5e e;

    public b5e(g5e g5eVar, int i, int i2) {
        this.e = g5eVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final int g() {
        return this.e.j() + this.c + this.d;
    }

    @Override
    public final Object get(int i) {
        brf.a(i, this.d);
        return this.e.get(i + this.c);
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
    public final g5e subList(int i, int i2) {
        brf.c(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.d;
    }
}
