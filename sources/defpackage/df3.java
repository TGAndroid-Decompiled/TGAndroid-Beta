package defpackage;
public final class df3 extends jf3 implements Comparable {
    public final int e;
    public final int f;

    public df3(int i, f9c f9cVar, int i2, gf3 gf3Var, int i3) {
        super(i, f9cVar, i2);
        int i4;
        this.e = wx6.c(i3, gf3Var.B0) ? 1 : 0;
        mr4 mr4Var = this.d;
        int i5 = mr4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = mr4Var.B) != -1) {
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
