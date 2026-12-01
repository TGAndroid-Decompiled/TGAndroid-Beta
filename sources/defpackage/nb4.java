package defpackage;
public final class nb4 implements Runnable {
    public final byte a;
    public final sb4 b;

    public nb4(sb4 sb4Var, byte b) {
        this.a = b;
        this.b = sb4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sb4 sb4Var = this.b;
        switch (b) {
            case 0:
                sb4Var.U = false;
                sb4Var.T = true;
                sb4Var.g();
                return;
            default:
                sb4Var.post(new nb4(sb4Var, (byte) 0));
                return;
        }
    }
}
