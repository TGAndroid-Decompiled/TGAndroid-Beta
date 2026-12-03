package defpackage;
public final class df3 extends jf3 implements Comparable {
    public final int e;
    public final int f;

    public df3(int i, q7c q7cVar, int i2, gf3 gf3Var, int i3) {
        super(i, q7cVar, i2);
        int i4;
        this.e = my6.c(i3, gf3Var.B0) ? 1 : 0;
        cr4 cr4Var = this.d;
        int i5 = cr4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = cr4Var.B) != -1) {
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
        return Integer.compare(this.f, ((df3) obj).f);
    }
}
