package defpackage;
public final class aj3 extends gj3 implements Comparable {
    public final int e;
    public final int f;

    public aj3(int i, hlc hlcVar, int i2, dj3 dj3Var, int i3) {
        super(i, hlcVar, i2);
        this.e = hd9.c(i3, dj3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((aj3) obj).f);
    }
}
