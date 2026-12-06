package defpackage;
public final class jf3 extends pf3 implements Comparable {
    public final int e;
    public final int f;

    public jf3(int i, l9c l9cVar, int i2, mf3 mf3Var, int i3) {
        super(i, l9cVar, i2);
        int i4;
        this.e = ez6.c(i3, mf3Var.B0) ? 1 : 0;
        or4 or4Var = this.d;
        int i5 = or4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = or4Var.B) != -1) {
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
        return Integer.compare(this.f, ((jf3) obj).f);
    }
}
