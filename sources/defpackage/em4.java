package defpackage;
public final class em4 implements Runnable {
    public final byte a;
    public final bn4 b;

    public em4(bn4 bn4Var, byte b) {
        this.a = b;
        this.b = bn4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bn4 bn4Var = this.b;
        switch (b) {
            case 0:
                bn4Var.w0();
                return;
            default:
                bn4Var.v0();
                return;
        }
    }
}
