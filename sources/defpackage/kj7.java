package defpackage;
public final class kj7 implements ax7 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final bk7 e;
    public final mk7 f;

    public kj7(mk7 mk7Var, int i, int i2, int i3, long j, bk7 bk7Var) {
        this.f = mk7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = bk7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ex7.H;
        bk7 bk7Var = this.e;
        int i4 = this.a;
        mk7 mk7Var = this.f;
        int i5 = ex7.G;
        if (i == i5 && ((Integer) objArr[0]).intValue() == i4) {
            int intValue = ((Integer) objArr[1]).intValue();
            boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
            boolean booleanValue2 = ((Boolean) objArr[3]).booleanValue();
            int intValue2 = ((Integer) objArr[4]).intValue();
            byte b = this.b;
            if (intValue < b / 2 && !booleanValue2 && booleanValue) {
                int i6 = this.c;
                long j = this.d;
                if (i6 != 0) {
                    mk7Var.k3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    mk7Var.k3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            mk7Var.getNotificationCenter().n(this, i5);
            mk7Var.getNotificationCenter().n(this, i3);
            if (bk7Var != null) {
                bk7Var.r(booleanValue);
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            mk7Var.getNotificationCenter().n(this, i5);
            mk7Var.getNotificationCenter().n(this, i3);
            if (bk7Var != null) {
                bk7Var.a();
            }
        }
    }
}
