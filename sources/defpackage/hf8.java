package defpackage;
public final class hf8 implements Runnable {
    public final byte a;
    public final ep2 b;

    public hf8(ep2 ep2Var, byte b) {
        this.a = b;
        this.b = ep2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ep2 ep2Var = this.b;
        switch (b) {
            case 0:
                ep2Var.E(1.0f);
                return;
            default:
                ep2Var.E(1.0f);
                return;
        }
    }
}
