package defpackage;
public final class hi7 implements nv7 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final zi7 e;
    public final lj7 f;

    public hi7(lj7 lj7Var, int i, int i2, int i3, long j, zi7 zi7Var) {
        this.f = lj7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = zi7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = rv7.H;
        zi7 zi7Var = this.e;
        int i4 = this.a;
        lj7 lj7Var = this.f;
        int i5 = rv7.G;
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
                    lj7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    lj7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            lj7Var.getNotificationCenter().n(this, i5);
            lj7Var.getNotificationCenter().n(this, i3);
            if (zi7Var != null) {
                zi7Var.m(booleanValue);
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            lj7Var.getNotificationCenter().n(this, i5);
            lj7Var.getNotificationCenter().n(this, i3);
            if (zi7Var != null) {
                zi7Var.a();
            }
        }
    }
}
