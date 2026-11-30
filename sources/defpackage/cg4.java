package defpackage;
public final class cg4 implements Runnable {
    public final byte a;
    public final eg4 b;

    public cg4(eg4 eg4Var, byte b) {
        this.a = b;
        this.b = eg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eg4 eg4Var = this.b;
        switch (b) {
            case 0:
                eg4Var.d();
                return;
            case 1:
                eg4Var.a();
                return;
            default:
                eg4Var.b(eg4Var.E);
                return;
        }
    }
}
