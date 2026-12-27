package defpackage;
public final class bt4 implements Runnable {
    public final byte a;
    public final gt4 b;
    public final rx9 c;

    public bt4(gt4 gt4Var, rx9 rx9Var, byte b) {
        this.a = b;
        this.b = gt4Var;
        this.c = rx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rx9 rx9Var = this.c;
        gt4 gt4Var = this.b;
        gt4Var.getClass();
        switch (b) {
            case 0:
                an.i3(new bt4(gt4Var, rx9Var, (byte) 1), 320L);
                return;
            default:
                rx9Var.a(new eq3(gt4Var, (byte) 9));
                return;
        }
    }
}
