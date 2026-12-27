package defpackage;
public final class r92 implements Runnable {
    public final byte a;
    public final oa2 b;
    public final int c;

    public r92(oa2 oa2Var, int i, byte b) {
        this.a = b;
        this.b = oa2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.w0(i, null);
                return;
            case 1:
                oa2Var.s0(i);
                return;
            default:
                oa2Var.w0(i, null);
                return;
        }
    }
}
