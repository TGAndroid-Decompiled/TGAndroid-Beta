package defpackage;
public final class oi7 implements Runnable {
    public final byte a;
    public final pi7 b;

    public oi7(pi7 pi7Var, byte b) {
        this.a = b;
        this.b = pi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pi7 pi7Var = this.b;
        switch (b) {
            case 0:
                pi7Var.x();
                return;
            default:
                pi7Var.m(true);
                return;
        }
    }
}
