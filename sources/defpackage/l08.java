package defpackage;
public final class l08 implements yvc {
    public final boolean[] a;
    public final int[] b;
    public final boolean c;
    public final ah3 d;
    public final boolean e;

    public l08(boolean[] zArr, int[] iArr, boolean z, ah3 ah3Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = ah3Var;
        this.e = z2;
    }

    @Override
    public final void a(Object obj) {
        ah3 ah3Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && !zArr[0] && this.c && (ah3Var = this.d) != null) {
            pz7 pz7Var = (pz7) ah3Var.a;
            if (!pz7Var.h) {
                if (this.e) {
                    pz7Var.A1(1, true);
                }
                cm.g3(new qy7(pz7Var, (byte) 3), 150L);
            }
        }
    }
}
