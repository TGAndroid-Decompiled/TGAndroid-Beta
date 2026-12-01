package defpackage;
public final class ss6 implements Runnable {
    public final byte a;
    public final ov6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public ss6(ov6 ov6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = ov6Var;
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
        ov6 ov6Var = this.b;
        switch (b) {
            case 0:
                ov6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                ov6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                ov6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
