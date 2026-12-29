package defpackage;
public final class kj4 implements Runnable {
    public final byte a;
    public final ik4 b;

    public kj4(ik4 ik4Var, byte b) {
        this.a = b;
        this.b = ik4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ik4 ik4Var = this.b;
        switch (b) {
            case 0:
                ik4Var.x0();
                return;
            default:
                ik4Var.w0();
                return;
        }
    }
}
