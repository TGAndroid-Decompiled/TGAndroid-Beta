package defpackage;
public final class ki7 implements qv7 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final cj7 e;
    public final oj7 f;

    public ki7(oj7 oj7Var, int i, int i2, int i3, long j, cj7 cj7Var) {
        this.f = oj7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = cj7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = uv7.H;
        cj7 cj7Var = this.e;
        int i4 = this.a;
        oj7 oj7Var = this.f;
        int i5 = uv7.G;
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
                    oj7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    oj7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            oj7Var.getNotificationCenter().n(this, i5);
            oj7Var.getNotificationCenter().n(this, i3);
            if (cj7Var != null) {
                cj7Var.m(booleanValue);
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            oj7Var.getNotificationCenter().n(this, i5);
            oj7Var.getNotificationCenter().n(this, i3);
            if (cj7Var != null) {
                cj7Var.a();
            }
        }
    }
}
