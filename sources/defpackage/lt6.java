package defpackage;
public final class lt6 implements Runnable {
    public final byte a;
    public final hw6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public lt6(hw6 hw6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = hw6Var;
        this.c = j;
        this.d = j2;
        this.e = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.e;
        long j = this.d;
        long j2 = this.c;
        hw6 hw6Var = this.b;
        switch (b) {
            case 0:
                hw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                hw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                hw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
