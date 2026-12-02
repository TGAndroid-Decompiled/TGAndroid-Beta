package defpackage;
public final class df3 extends jf3 implements Comparable {
    public final int e;
    public final int f;

    public df3(int i, r7c r7cVar, int i2, gf3 gf3Var, int i3) {
        super(i, r7cVar, i2);
        int i4;
        this.e = ny6.c(i3, gf3Var.B0) ? 1 : 0;
        dr4 dr4Var = this.d;
        int i5 = dr4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = dr4Var.B) != -1) {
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
