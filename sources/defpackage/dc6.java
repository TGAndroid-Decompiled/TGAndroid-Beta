package defpackage;
public final class dc6 implements Runnable {
    public final byte a;
    public final ec6 b;
    public final ic6 c;

    public dc6(ec6 ec6Var, ic6 ic6Var, byte b) {
        this.a = b;
        this.b = ec6Var;
        this.c = ic6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ic6 ic6Var = this.c;
        ec6 ec6Var = this.b;
        switch (b) {
            case 0:
                ec6Var.l(ic6Var, false);
                return;
            default:
                ec6Var.l(ic6Var, false);
                return;
        }
    }
}
