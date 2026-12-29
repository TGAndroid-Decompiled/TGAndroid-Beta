package defpackage;
public final class cn9 implements Runnable {
    public final byte a;
    public final gn9 b;

    public cn9(gn9 gn9Var, byte b) {
        this.a = b;
        this.b = gn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gn9 gn9Var = this.b;
        switch (b) {
            case 0:
                gn9Var.U0();
                return;
            default:
                gn9Var.g2.O(true);
                nm.i3(new cn9(gn9Var, (byte) 0), 150L);
                return;
        }
    }
}
