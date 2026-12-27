package defpackage;
public final class o33 implements Runnable {
    public final byte a;
    public final yf1 b;
    public final ff1 c;

    public o33(yf1 yf1Var, ff1 ff1Var, byte b) {
        this.a = b;
        this.b = yf1Var;
        this.c = ff1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ff1 ff1Var = this.c;
        yf1 yf1Var = this.b;
        switch (b) {
            case 0:
                yf1Var.a(ff1Var);
                return;
            default:
                yf1Var.a(ff1Var);
                return;
        }
    }
}
