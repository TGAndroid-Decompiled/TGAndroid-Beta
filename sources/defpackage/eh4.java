package defpackage;
public final class eh4 implements Runnable {
    public final byte a;
    public final gh4 b;

    public eh4(gh4 gh4Var, byte b) {
        this.a = b;
        this.b = gh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gh4 gh4Var = this.b;
        switch (b) {
            case 0:
                gh4Var.d();
                return;
            case 1:
                gh4Var.a();
                return;
            default:
                gh4Var.b(gh4Var.E);
                return;
        }
    }
}
