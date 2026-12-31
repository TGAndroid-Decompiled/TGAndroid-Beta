package defpackage;
public final class ph9 implements Runnable {
    public final byte a;
    public final th9 b;

    public ph9(th9 th9Var, byte b) {
        this.a = b;
        this.b = th9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        th9 th9Var = this.b;
        switch (b) {
            case 0:
                th9Var.U0();
                return;
            default:
                th9Var.g2.O(true);
                pm.i3(new ph9(th9Var, (byte) 0), 150L);
                return;
        }
    }
}
