package defpackage;
public final class sf4 implements Runnable {
    public final byte a;
    public final rg4 b;

    public sf4(rg4 rg4Var, byte b) {
        this.a = b;
        this.b = rg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rg4 rg4Var = this.b;
        switch (b) {
            case 0:
                rg4Var.p0();
                return;
            default:
                rg4Var.o0();
                return;
        }
    }
}
