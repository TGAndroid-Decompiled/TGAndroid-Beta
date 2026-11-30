package defpackage;
public final class rd2 implements Runnable {
    public final byte a;
    public final zd2 b;
    public final long c;

    public rd2(zd2 zd2Var, long j, byte b) {
        this.a = b;
        this.b = zd2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        zd2 zd2Var = this.b;
        switch (b) {
            case 0:
                zd2Var.n = j;
                zd2Var.r = true;
                zd2Var.c0();
                return;
            default:
                zd2Var.h0(j);
                return;
        }
    }
}
