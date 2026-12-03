package defpackage;
public final class ui9 implements Runnable {
    public final byte a;
    public final xi9 b;

    public ui9(xi9 xi9Var, byte b) {
        this.a = b;
        this.b = xi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                xi9Var.T0();
                return;
            default:
                xi9Var.Z1.O(true);
                pl.f3(new ui9(xi9Var, (byte) 0), 150L);
                return;
        }
    }
}
