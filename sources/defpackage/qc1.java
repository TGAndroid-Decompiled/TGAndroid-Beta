package defpackage;
public final class qc1 implements Runnable {
    public final byte a;
    public final sc1 b;

    public qc1(sc1 sc1Var, byte b) {
        this.a = b;
        this.b = sc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sc1 sc1Var = this.b;
        switch (b) {
            case 0:
                sc1Var.x = false;
                sc1Var.c();
                return;
            default:
                sc1Var.a.setVisibility(4);
                return;
        }
    }
}
