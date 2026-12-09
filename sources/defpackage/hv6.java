package defpackage;
public final class hv6 implements Runnable {
    public final byte a;
    public final dy6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public hv6(dy6 dy6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = dy6Var;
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
        dy6 dy6Var = this.b;
        switch (b) {
            case 0:
                dy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                dy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                dy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
