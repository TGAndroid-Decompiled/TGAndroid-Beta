package defpackage;
public final class js7 implements fkc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final qj4 d;
    public final boolean e;

    public js7(boolean[] zArr, int[] iArr, boolean z, qj4 qj4Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = qj4Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        qj4 qj4Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (qj4Var = this.d) != null) {
            lr7 lr7Var = (lr7) qj4Var.b;
            if (!lr7Var.h) {
                if (this.e) {
                    lr7Var.n1(1, true);
                }
                pl.f3(new lq7(lr7Var, (byte) 5), 150L);
            }
        }
    }
}
