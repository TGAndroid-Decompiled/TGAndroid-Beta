package defpackage;
public final class pg implements Runnable {
    public final byte a;
    public final rs7 b;

    public pg(rs7 rs7Var, byte b) {
        this.a = b;
        this.b = rs7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rs7 rs7Var = this.b;
        switch (b) {
            case 0:
                rs7Var.p(false);
                return;
            case 1:
                rs7Var.p(false);
                return;
            default:
                rs7Var.p(true);
                return;
        }
    }
}
