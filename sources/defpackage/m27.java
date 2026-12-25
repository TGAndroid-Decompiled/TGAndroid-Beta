package defpackage;
public final class m27 implements Runnable {
    public final byte a;
    public final i57 b;
    public final long c;
    public final long d;
    public final int[] e;

    public m27(i57 i57Var, long j, long j2, int[] iArr, byte b) {
        this.a = b;
        this.b = i57Var;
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
        i57 i57Var = this.b;
        switch (b) {
            case 0:
                i57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            case 1:
                i57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
            default:
                i57Var.getNotificationCenter().k(37, Long.valueOf(j2), Long.valueOf(j), iArr);
                return;
        }
    }
}
