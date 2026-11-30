package defpackage;
public final class ur6 implements Runnable {
    public final byte a;
    public final qu6 b;
    public final long c;
    public final long d;
    public final int[] e;

    public ur6(qu6 qu6Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = qu6Var;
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
        qu6 qu6Var = this.b;
        switch (b) {
            case 0:
                qu6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                qu6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                qu6Var.getNotificationCenter().k(35, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
