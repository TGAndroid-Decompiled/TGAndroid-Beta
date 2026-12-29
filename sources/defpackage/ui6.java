package defpackage;
public final class ui6 implements Runnable {
    public final byte a;
    public final fj6 b;
    public final int c;

    public ui6(fj6 fj6Var, int i, byte b) {
        this.a = b;
        this.b = fj6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fj6 fj6Var = this.b;
        switch (b) {
            case 0:
                fj6Var.P = false;
                fj6Var.j(i);
                return;
            case 1:
                fj6Var.P = false;
                fj6Var.j(i);
                return;
            case 2:
                fj6Var.Z0(i, null, true, null);
                return;
            default:
                fj6Var.Z0(i, null, true, null);
                return;
        }
    }
}
