package defpackage;
public final class ab1 implements Runnable {
    public final byte a;
    public final cb1 b;

    public ab1(cb1 cb1Var, byte b) {
        this.a = b;
        this.b = cb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cb1 cb1Var = this.b;
        switch (b) {
            case 0:
                cb1Var.x = false;
                cb1Var.c();
                return;
            default:
                cb1Var.a.setVisibility(4);
                return;
        }
    }
}
