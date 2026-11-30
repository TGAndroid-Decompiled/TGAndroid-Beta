package defpackage;
public final class pd3 extends vd3 implements Comparable {
    public final int e;
    public final int f;

    public pd3(int i, r5c r5cVar, int i2, sd3 sd3Var, int i3) {
        super(i, r5cVar, i2);
        int i4;
        this.e = uv6.c(i3, sd3Var.B0) ? 1 : 0;
        np4 np4Var = this.d;
        int i5 = np4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = np4Var.B) != -1) {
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
        return Integer.compare(this.f, ((pd3) obj).f);
    }
}
