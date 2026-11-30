package defpackage;
public final class n81 implements Runnable {
    public final byte a;
    public final k91 b;

    public n81(k91 k91Var, byte b) {
        this.a = b;
        this.b = k91Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k91 k91Var = this.b;
        switch (b) {
            case 0:
                k91Var.j0(false);
                return;
            default:
                k91Var.a0();
                return;
        }
    }
}
