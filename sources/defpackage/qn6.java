package defpackage;
public final class qn6 implements Runnable {
    public final byte a;
    public final sm3 b;

    public qn6(sm3 sm3Var, byte b) {
        this.a = b;
        this.b = sm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sm3 sm3Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new qn6(sm3Var, (byte) 1));
                return;
            default:
                sm3Var.a("CANCELLED");
                return;
        }
    }
}
