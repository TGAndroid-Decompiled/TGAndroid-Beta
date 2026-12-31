package defpackage;
public final class ro8 implements Runnable {
    public final byte a;
    public final uo8 b;

    public ro8(uo8 uo8Var, byte b) {
        this.a = b;
        this.b = uo8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uo8 uo8Var = this.b;
        switch (b) {
            case 0:
                uo8Var.a(true);
                return;
            default:
                uo8Var.d();
                return;
        }
    }
}
