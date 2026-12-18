package defpackage;
public final class sd8 implements Runnable {
    public final byte a;
    public final co2 b;

    public sd8(co2 co2Var, byte b) {
        this.a = b;
        this.b = co2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        co2 co2Var = this.b;
        switch (b) {
            case 0:
                co2Var.E(1.0f);
                return;
            default:
                co2Var.E(1.0f);
                return;
        }
    }
}
