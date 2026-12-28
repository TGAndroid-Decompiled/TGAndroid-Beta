package defpackage;
public final class nu7 implements d8f {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final p77 d;
    public final boolean e;

    public nu7(boolean[] zArr, int[] iArr, boolean z, p77 p77Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = p77Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        p77 p77Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (p77Var = this.d) != null) {
            st7 st7Var = (st7) p77Var.b;
            if (!st7Var.h) {
                if (this.e) {
                    st7Var.y1(1, true);
                }
                nm.i3(new ss7(st7Var, (byte) 4), 150L);
            }
        }
    }
}
