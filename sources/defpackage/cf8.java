package defpackage;
public final class cf8 implements Runnable {
    public final byte a;
    public final wo2 b;

    public cf8(wo2 wo2Var, byte b) {
        this.a = b;
        this.b = wo2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wo2 wo2Var = this.b;
        switch (b) {
            case 0:
                wo2Var.E(1.0f);
                return;
            default:
                wo2Var.E(1.0f);
                return;
        }
    }
}
