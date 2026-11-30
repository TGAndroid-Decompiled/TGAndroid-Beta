package defpackage;
public final class gz7 implements Runnable {
    public final byte a;
    public final ueb b;

    public gz7(ueb uebVar, byte b) {
        this.a = b;
        this.b = uebVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ueb uebVar = this.b;
        switch (b) {
            case 0:
                wz7 wz7Var = uebVar.e2;
                if (wz7Var != null) {
                    wz7Var.J0();
                    return;
                }
                return;
            default:
                uebVar.u2.q1.setVisibility(8);
                return;
        }
    }
}
