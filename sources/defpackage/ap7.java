package defpackage;
public final class ap7 implements r28 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final rp7 e;
    public final cq7 f;

    public ap7(cq7 cq7Var, int i, int i2, int i3, long j, rp7 rp7Var) {
        this.f = cq7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = rp7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.H;
        rp7 rp7Var = this.e;
        int i4 = this.a;
        cq7 cq7Var = this.f;
        int i5 = v28.G;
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
                    cq7Var.m3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    cq7Var.m3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            cq7Var.getNotificationCenter().n(this, i5);
            cq7Var.getNotificationCenter().n(this, i3);
            if (rp7Var != null) {
                rp7Var.f(booleanValue);
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            cq7Var.getNotificationCenter().n(this, i5);
            cq7Var.getNotificationCenter().n(this, i3);
            if (rp7Var != null) {
                rp7Var.a();
            }
        }
    }
}
