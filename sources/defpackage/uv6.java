package defpackage;
public final class uv6 implements Runnable {
    public final byte a;
    public final qy6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public uv6(qy6 qy6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = qy6Var;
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
        qy6 qy6Var = this.b;
        switch (b) {
            case 0:
                qy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                qy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                qy6Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
