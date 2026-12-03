package defpackage;
public final class ef3 extends kf3 implements Comparable {
    public final int e;
    public final int f;

    public ef3(int i, r7c r7cVar, int i2, hf3 hf3Var, int i3) {
        super(i, r7cVar, i2);
        int i4;
        this.e = x07.c(i3, hf3Var.B0) ? 1 : 0;
        er4 er4Var = this.d;
        int i5 = er4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = er4Var.B) != -1) {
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
        return Integer.compare(this.f, ((ef3) obj).f);
    }
}
