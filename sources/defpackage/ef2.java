package defpackage;
public final class ef2 implements Runnable {
    public final byte a;
    public final mf2 b;
    public final long c;

    public ef2(mf2 mf2Var, long j, byte b) {
        this.a = b;
        this.b = mf2Var;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        long j = this.c;
        mf2 mf2Var = this.b;
        switch (b) {
            case 0:
                mf2Var.n = j;
                mf2Var.r = true;
                mf2Var.l0();
                return;
            default:
                mf2Var.q0(j);
                return;
        }
    }
}
