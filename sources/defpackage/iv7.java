package defpackage;
public final class iv7 implements Runnable {
    public final byte a;
    public final rv7 b;

    public iv7(rv7 rv7Var, byte b) {
        this.a = b;
        this.b = rv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rv7 rv7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                rv7Var.c();
                return;
            case 1:
                rv7Var.getClass();
                rv7Var.i = new iv7(rv7Var, (byte) 2);
                return;
            default:
                rv7Var.o();
                return;
        }
    }
}
