package defpackage;
public final class me3 extends se3 implements Comparable {
    public final int e;
    public final int f;

    public me3(int i, u4c u4cVar, int i2, pe3 pe3Var, int i3) {
        super(i, u4cVar, i2);
        int i4;
        this.e = ow6.c(i3, pe3Var.B0) ? 1 : 0;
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
        return Integer.compare(this.f, ((me3) obj).f);
    }
}
