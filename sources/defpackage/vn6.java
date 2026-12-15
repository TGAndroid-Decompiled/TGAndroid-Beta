package defpackage;
public final class vn6 implements Runnable {
    public final byte a;
    public final bi3 b;

    public vn6(bi3 bi3Var, byte b) {
        this.a = b;
        this.b = bi3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bi3 bi3Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new vn6(bi3Var, (byte) 1));
                return;
            default:
                bi3Var.a("CANCELLED");
                return;
        }
    }
}
