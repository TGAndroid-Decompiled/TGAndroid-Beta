package defpackage;
public final class tn5 implements Runnable {
    public final byte a;
    public final un5 b;

    public tn5(un5 un5Var, byte b) {
        this.a = b;
        this.b = un5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        un5 un5Var = this.b;
        switch (b) {
            case 0:
                un5Var.e.P(true);
                return;
            default:
                un5Var.e.P(true);
                return;
        }
    }
}
