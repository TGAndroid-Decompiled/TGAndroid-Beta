package defpackage;
public final class bo7 implements r18 {
    public final int a;
    public final byte b;
    public final int c;
    public final long d;
    public final to7 e;
    public final ep7 f;

    public bo7(ep7 ep7Var, int i, int i2, int i3, long j, to7 to7Var) {
        this.f = ep7Var;
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = j;
        this.e = to7Var;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.H;
        to7 to7Var = this.e;
        int i4 = this.a;
        ep7 ep7Var = this.f;
        int i5 = v18.G;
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
                    ep7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 3, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                } else {
                    ep7Var.h3(j, 0L, false, b, i6, 0, false, 0, this.a, 2, intValue2, 0, 0L, -1, 0, 0, 0, false, 0, true, false, false, null, 0L);
                    return;
                }
            }
            ep7Var.getNotificationCenter().n(this, i5);
            ep7Var.getNotificationCenter().n(this, i3);
            if (to7Var != null) {
                to7Var.i(booleanValue);
            }
        } else if (i == i3 && ((Integer) objArr[0]).intValue() == i4) {
            ep7Var.getNotificationCenter().n(this, i5);
            ep7Var.getNotificationCenter().n(this, i3);
            if (to7Var != null) {
                to7Var.a();
            }
        }
    }
}
