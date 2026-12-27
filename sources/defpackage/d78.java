package defpackage;
public final class d78 implements Runnable {
    public final byte a;
    public final f78 b;

    public d78(f78 f78Var, byte b) {
        this.a = b;
        this.b = f78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f78 f78Var = this.b;
        switch (b) {
            case 0:
                f78Var.k0();
                return;
            default:
                f78Var.j0();
                return;
        }
    }
}
