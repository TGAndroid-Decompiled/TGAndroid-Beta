package defpackage;
public final class nf3 extends tf3 implements Comparable {
    public final int e;
    public final int f;

    public nf3(int i, fac facVar, int i2, qf3 qf3Var, int i3) {
        super(i, facVar, i2);
        int i4;
        this.e = j07.c(i3, qf3Var.B0) ? 1 : 0;
        ur4 ur4Var = this.d;
        int i5 = ur4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = ur4Var.B) != -1) {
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
        return Integer.compare(this.f, ((nf3) obj).f);
    }
}
