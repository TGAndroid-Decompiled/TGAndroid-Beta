package defpackage;
public final class ghe extends nhe {
    public final transient int c;
    public final transient int d;
    public final nhe e;

    public ghe(nhe nheVar, int i, int i2) {
        this.e = nheVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final int g() {
        return this.e.j() + this.c + this.d;
    }

    @Override
    public final Object get(int i) {
        bsf.a(i, this.d);
        return this.e.get(i + this.c);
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
    public final nhe subList(int i, int i2) {
        bsf.b(i, i2, this.d);
        int i3 = this.c;
        return this.e.subList(i + i3, i2 + i3);
    }

    @Override
    public final int size() {
        return this.d;
    }
}
