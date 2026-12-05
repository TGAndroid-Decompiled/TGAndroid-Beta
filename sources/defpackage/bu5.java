package defpackage;
public final class bu5 implements Runnable {
    public final byte a;
    public final du5 b;
    public final s78 c;

    public bu5(du5 du5Var, s78 s78Var, byte b) {
        this.a = b;
        this.b = du5Var;
        this.c = s78Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s78 s78Var = this.c;
        du5 du5Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new bu5(du5Var, s78Var, (byte) 1));
                return;
            default:
                du5Var.i = s78Var.a;
                return;
        }
    }
}
