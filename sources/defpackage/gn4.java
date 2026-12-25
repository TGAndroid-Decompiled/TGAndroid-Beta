package defpackage;
public final class gn4 implements Runnable {
    public final byte a;
    public final eo4 b;

    public gn4(eo4 eo4Var, byte b) {
        this.a = b;
        this.b = eo4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eo4 eo4Var = this.b;
        switch (b) {
            case 0:
                eo4Var.x0();
                return;
            default:
                eo4Var.w0();
                return;
        }
    }
}
