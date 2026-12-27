package defpackage;
public final class t27 implements Runnable {
    public final byte a;
    public final q57 b;
    public final long c;
    public final long d;
    public final int[] e;

    public t27(q57 q57Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = q57Var;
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
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                q57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                q57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                q57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
