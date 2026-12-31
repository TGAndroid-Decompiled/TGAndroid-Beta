package defpackage;
public final class ie3 extends oe3 implements Comparable {
    public final int e;
    public final int f;

    public ie3(int i, i8f i8fVar, int i2, le3 le3Var, int i3) {
        super(i, i8fVar, i2);
        this.e = dd8.c(i3, le3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((ie3) obj).f);
    }
}
