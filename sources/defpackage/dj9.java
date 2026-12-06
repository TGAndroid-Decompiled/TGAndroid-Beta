package defpackage;
public final class dj9 implements Runnable {
    public final byte a;
    public final pk9 b;

    public dj9(pk9 pk9Var, byte b) {
        this.a = b;
        this.b = pk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk9 pk9Var = this.b;
        switch (b) {
            case 0:
                gk9 gk9Var = pk9Var.e;
                if (gk9Var != null) {
                    gk9Var.s(pk9Var.K);
                    return;
                }
                return;
            case 1:
                pk9Var.e.t(fk9.a);
                return;
            case 2:
                pk9Var.e.t(fk9.b);
                return;
            default:
                pk9Var.e.t(fk9.c);
                return;
        }
    }
}
