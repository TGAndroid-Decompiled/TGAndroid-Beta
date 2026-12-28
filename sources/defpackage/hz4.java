package defpackage;
public final class hz4 implements Runnable {
    public final byte a;
    public final kz4 b;

    public hz4(kz4 kz4Var, byte b) {
        this.a = b;
        this.b = kz4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kz4 kz4Var = this.b;
        switch (b) {
            case 0:
                kz4Var.dismiss();
                return;
            default:
                kz4Var.A0();
                return;
        }
    }
}
