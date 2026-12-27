package defpackage;
public final class i35 implements Runnable {
    public final byte a;
    public final l35 b;

    public i35(l35 l35Var, byte b) {
        this.a = b;
        this.b = l35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l35 l35Var = this.b;
        switch (b) {
            case 0:
                l35Var.dismiss();
                return;
            default:
                l35Var.A0();
                return;
        }
    }
}
