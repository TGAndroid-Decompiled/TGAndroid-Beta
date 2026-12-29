package defpackage;
public final class iz4 implements Runnable {
    public final byte a;
    public final lz4 b;

    public iz4(lz4 lz4Var, byte b) {
        this.a = b;
        this.b = lz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lz4 lz4Var = this.b;
        switch (b) {
            case 0:
                lz4Var.dismiss();
                return;
            default:
                lz4Var.A0();
                return;
        }
    }
}
