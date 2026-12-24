package defpackage;
public final class a37 implements Runnable {
    public final byte a;
    public final x57 b;
    public final long c;
    public final long d;
    public final int[] e;

    public a37(x57 x57Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = x57Var;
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
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                x57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                x57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
