package defpackage;
public final class n35 implements Runnable {
    public final byte a;
    public final q35 b;

    public n35(q35 q35Var, byte b) {
        this.a = b;
        this.b = q35Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q35 q35Var = this.b;
        switch (b) {
            case 0:
                q35Var.dismiss();
                return;
            default:
                q35Var.A0();
                return;
        }
    }
}
