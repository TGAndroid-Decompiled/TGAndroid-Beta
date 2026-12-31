package defpackage;
public final class s91 implements Runnable {
    public final byte a;
    public final la1 b;

    public s91(la1 la1Var, byte b) {
        this.a = b;
        this.b = la1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        la1 la1Var = this.b;
        switch (b) {
            case 0:
                la1Var.s0(false);
                return;
            default:
                la1Var.j0();
                return;
        }
    }
}
