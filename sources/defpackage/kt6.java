package defpackage;
public final class kt6 implements Runnable {
    public final byte a;
    public final gw6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public kt6(gw6 gw6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = gw6Var;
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
        gw6 gw6Var = this.b;
        switch (b) {
            case 0:
                gw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                gw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                gw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
