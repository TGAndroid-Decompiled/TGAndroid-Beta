package defpackage;
public final class nj7 implements tw7 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final ek7 e;
    public final pk7 f;

    public nj7(pk7 pk7Var, int i, int i2, int i3, long j, ek7 ek7Var) {
        this.f = pk7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = ek7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = xw7.H;
        ek7 ek7Var = this.e;
        int i4 = this.a;
        pk7 pk7Var = this.f;
        int i5 = xw7.G;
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
                    pk7Var.j3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    pk7Var.j3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            pk7Var.getNotificationCenter().n(this, i5);
            pk7Var.getNotificationCenter().n(this, i3);
            if (ek7Var != null) {
                ek7Var.e();
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            pk7Var.getNotificationCenter().n(this, i5);
            pk7Var.getNotificationCenter().n(this, i3);
            if (ek7Var != null) {
                ek7Var.a();
            }
        }
    }
}
