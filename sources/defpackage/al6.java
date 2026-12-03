package defpackage;
public final class al6 implements Runnable {
    public final byte a;
    public final xl3 b;

    public al6(xl3 xl3Var, byte b) {
        this.a = b;
        this.b = xl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xl3 xl3Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new al6(xl3Var, (byte) 1));
                return;
            default:
                xl3Var.a("CANCELLED");
                return;
        }
    }
}
