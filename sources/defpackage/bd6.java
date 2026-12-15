package defpackage;
public final class bd6 implements Runnable {
    public final byte a;
    public final cd6 b;
    public final gd6 c;

    public bd6(cd6 cd6Var, gd6 gd6Var, byte b) {
        this.a = b;
        this.b = cd6Var;
        this.c = gd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gd6 gd6Var = this.c;
        cd6 cd6Var = this.b;
        switch (b) {
            case 0:
                cd6Var.l(gd6Var, false);
                return;
            default:
                cd6Var.l(gd6Var, false);
                return;
        }
    }
}
