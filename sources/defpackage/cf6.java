package defpackage;
public final class cf6 implements Runnable {
    public final byte a;
    public final pw5 b;
    public final lf6 c;

    public cf6(pw5 pw5Var, lf6 lf6Var, byte b) {
        this.a = b;
        this.b = pw5Var;
        this.c = lf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lf6 lf6Var = this.c;
        pw5 pw5Var = this.b;
        switch (b) {
            case 0:
                pw5Var.run();
                lf6Var.a();
                return;
            default:
                pw5Var.run();
                lf6Var.a();
                return;
        }
    }
}
