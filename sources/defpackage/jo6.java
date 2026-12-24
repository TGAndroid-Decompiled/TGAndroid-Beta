package defpackage;
public final class jo6 implements Runnable {
    public final byte a;
    public final zh3 b;

    public jo6(zh3 zh3Var, byte b) {
        this.a = b;
        this.b = zh3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zh3 zh3Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new jo6(zh3Var, (byte) 1));
                return;
            default:
                zh3Var.a("CANCELLED");
                return;
        }
    }
}
