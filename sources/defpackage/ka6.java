package defpackage;
public final class ka6 implements Runnable {
    public final byte a;
    public final la6 b;
    public final pa6 c;

    public ka6(la6 la6Var, pa6 pa6Var, byte b) {
        this.a = b;
        this.b = la6Var;
        this.c = pa6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pa6 pa6Var = this.c;
        la6 la6Var = this.b;
        switch (b) {
            case 0:
                la6Var.l(pa6Var, false);
                return;
            default:
                la6Var.l(pa6Var, false);
                return;
        }
    }
}
