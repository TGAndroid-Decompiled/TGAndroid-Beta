package defpackage;
public final class sw4 implements Runnable {
    public final byte a;
    public final vw4 b;

    public sw4(vw4 vw4Var, byte b) {
        this.a = b;
        this.b = vw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vw4 vw4Var = this.b;
        switch (b) {
            case 0:
                vw4Var.dismiss();
                return;
            default:
                vw4Var.z0();
                return;
        }
    }
}
