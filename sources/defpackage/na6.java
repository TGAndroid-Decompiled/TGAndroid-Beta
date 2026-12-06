package defpackage;
public final class na6 implements Runnable {
    public final byte a;
    public final sa6 b;

    public na6(sa6 sa6Var, byte b) {
        this.a = b;
        this.b = sa6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sa6 sa6Var = this.b;
        switch (b) {
            case 0:
                sa6Var.b();
                return;
            default:
                sa6Var.c();
                return;
        }
    }
}
