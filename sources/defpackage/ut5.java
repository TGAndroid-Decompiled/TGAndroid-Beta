package defpackage;
public final class ut5 implements Runnable {
    public final byte a;
    public final wt5 b;
    public final j68 c;

    public ut5(wt5 wt5Var, j68 j68Var, byte b) {
        this.a = b;
        this.b = wt5Var;
        this.c = j68Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j68 j68Var = this.c;
        wt5 wt5Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new ut5(wt5Var, j68Var, (byte) 1));
                return;
            default:
                wt5Var.i = j68Var.a;
                return;
        }
    }
}
