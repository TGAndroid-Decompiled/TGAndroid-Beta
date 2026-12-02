package defpackage;
public final class ki0 implements Runnable {
    public final byte a;
    public final mi0 b;

    public ki0(mi0 mi0Var, byte b) {
        this.a = b;
        this.b = mi0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mi0 mi0Var = this.b;
        switch (b) {
            case 0:
                mi0Var.a(null, false);
                return;
            default:
                mi0Var.b(true);
                return;
        }
    }
}
