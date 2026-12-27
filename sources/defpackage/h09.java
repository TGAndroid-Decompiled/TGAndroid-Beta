package defpackage;
public final class h09 implements Runnable {
    public final byte a;
    public final k09 b;

    public h09(k09 k09Var, byte b) {
        this.a = b;
        this.b = k09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k09 k09Var = this.b;
        switch (b) {
            case 0:
                k09Var.a(true);
                return;
            default:
                k09Var.d();
                return;
        }
    }
}
