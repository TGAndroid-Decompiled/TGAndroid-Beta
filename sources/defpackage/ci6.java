package defpackage;
public final class ci6 implements Runnable {
    public final byte a;
    public final ik3 b;

    public ci6(ik3 ik3Var, byte b) {
        this.a = b;
        this.b = ik3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ik3 ik3Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ci6(ik3Var, (byte) 1));
                return;
            default:
                ik3Var.a("CANCELLED");
                return;
        }
    }
}
