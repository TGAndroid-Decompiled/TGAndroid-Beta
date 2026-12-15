package defpackage;
public final class ii7 implements ov7 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final aj7 e;
    public final mj7 f;

    public ii7(mj7 mj7Var, int i, int i2, int i3, long j, aj7 aj7Var) {
        this.f = mj7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = aj7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.H;
        aj7 aj7Var = this.e;
        int i4 = this.a;
        mj7 mj7Var = this.f;
        int i5 = sv7.G;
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
                    mj7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    mj7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            mj7Var.getNotificationCenter().n(this, i5);
            mj7Var.getNotificationCenter().n(this, i3);
            if (aj7Var != null) {
                aj7Var.m(booleanValue);
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            mj7Var.getNotificationCenter().n(this, i5);
            mj7Var.getNotificationCenter().n(this, i3);
            if (aj7Var != null) {
                aj7Var.a();
            }
        }
    }
}
