package defpackage;
public final class ef7 implements gr7 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final uf7 e;
    public final fg7 f;

    public ef7(fg7 fg7Var, int i, int i2, int i3, long j, uf7 uf7Var) {
        this.f = fg7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = uf7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = kr7.H;
        uf7 uf7Var = this.e;
        int i4 = this.a;
        fg7 fg7Var = this.f;
        int i5 = kr7.G;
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
                    fg7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    fg7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            fg7Var.getNotificationCenter().n(this, i5);
            fg7Var.getNotificationCenter().n(this, i3);
            if (uf7Var != null) {
                uf7Var.l(booleanValue);
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            fg7Var.getNotificationCenter().n(this, i5);
            fg7Var.getNotificationCenter().n(this, i3);
            if (uf7Var != null) {
                uf7Var.a();
            }
        }
    }
}
