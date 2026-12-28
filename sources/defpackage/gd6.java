package defpackage;
public final class gd6 implements Runnable {
    public final byte a;
    public final hd6 b;
    public final ld6 c;

    public gd6(hd6 hd6Var, ld6 ld6Var, byte b) {
        this.a = b;
        this.b = hd6Var;
        this.c = ld6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ld6 ld6Var = this.c;
        hd6 hd6Var = this.b;
        switch (b) {
            case 0:
                hd6Var.l(ld6Var, false);
                return;
            default:
                hd6Var.l(ld6Var, false);
                return;
        }
    }
}
