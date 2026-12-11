package defpackage;
public final class um6 implements Runnable {
    public final byte a;
    public final fm3 b;

    public um6(fm3 fm3Var, byte b) {
        this.a = b;
        this.b = fm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fm3 fm3Var = this.b;
        switch (b) {
            case 0:
                am.f3(new um6(fm3Var, (byte) 1));
                return;
            default:
                fm3Var.a("CANCELLED");
                return;
        }
    }
}
