package defpackage;
public final class rq6 implements Runnable {
    public final byte a;
    public final ot6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public rq6(ot6 ot6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = ot6Var;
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
        ot6 ot6Var = this.b;
        switch (b) {
            case 0:
                ot6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                ot6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                ot6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
