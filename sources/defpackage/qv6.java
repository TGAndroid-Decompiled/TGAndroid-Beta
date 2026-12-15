package defpackage;
public final class qv6 implements Runnable {
    public final byte a;
    public final my6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public qv6(my6 my6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = my6Var;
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
        my6 my6Var = this.b;
        switch (b) {
            case 0:
                my6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                my6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                my6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
