package defpackage;
public final class mt6 implements Runnable {
    public final byte a;
    public final iw6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public mt6(iw6 iw6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = iw6Var;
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
        iw6 iw6Var = this.b;
        switch (b) {
            case 0:
                iw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                iw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                iw6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
