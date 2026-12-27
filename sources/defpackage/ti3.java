package defpackage;
public final class ti3 extends zi3 implements Comparable {
    public final int e;
    public final int f;

    public ti3(int i, v5e v5eVar, int i2, wi3 wi3Var, int i3) {
        super(i, v5eVar, i2);
        this.e = de9.c(i3, wi3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((ti3) obj).f);
    }
}
