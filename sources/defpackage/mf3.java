package defpackage;
public final class mf3 extends sf3 implements Comparable {
    public final int e;
    public final int f;

    public mf3(int i, z9c z9cVar, int i2, pf3 pf3Var, int i3) {
        super(i, z9cVar, i2);
        int i4;
        this.e = xz6.c(i3, pf3Var.B0) ? 1 : 0;
        sr4 sr4Var = this.d;
        int i5 = sr4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = sr4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override
    public final int a() {
        return this.e;
    }

    @Override
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((mf3) obj).f);
    }
}
