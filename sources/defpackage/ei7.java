package defpackage;
public final class ei7 implements kv7 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final wi7 e;
    public final ij7 f;

    public ei7(ij7 ij7Var, int i, int i2, int i3, long j, wi7 wi7Var) {
        this.f = ij7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = wi7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ov7.H;
        wi7 wi7Var = this.e;
        int i4 = this.a;
        ij7 ij7Var = this.f;
        int i5 = ov7.G;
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
                    ij7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    ij7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            ij7Var.getNotificationCenter().n(this, i5);
            ij7Var.getNotificationCenter().n(this, i3);
            if (wi7Var != null) {
                wi7Var.m(booleanValue);
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            ij7Var.getNotificationCenter().n(this, i5);
            ij7Var.getNotificationCenter().n(this, i3);
            if (wi7Var != null) {
                wi7Var.a();
            }
        }
    }
}
