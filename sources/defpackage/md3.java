package defpackage;
public final class md3 extends sd3 implements Comparable {
    public final int e;
    public final int f;

    public md3(int i, k4c k4cVar, int i2, pd3 pd3Var, int i3) {
        super(i, k4cVar, i2);
        int i4;
        this.e = uv6.c(i3, pd3Var.B0) ? 1 : 0;
        ip4 ip4Var = this.d;
        int i5 = ip4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = ip4Var.B) != -1) {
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
        return Integer.compare(this.f, ((md3) obj).f);
    }
}
