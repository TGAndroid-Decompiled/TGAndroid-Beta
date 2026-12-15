package defpackage;
public final class sw9 implements Runnable {
    public final byte a;
    public final vw9 b;

    public sw9(vw9 vw9Var, byte b) {
        this.a = b;
        this.b = vw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vw9 vw9Var = this.b;
        switch (b) {
            case 0:
                if (vw9Var.W != 0) {
                    vw9Var.V = true;
                    return;
                }
                return;
            default:
                vw9Var.c();
                return;
        }
    }
}
