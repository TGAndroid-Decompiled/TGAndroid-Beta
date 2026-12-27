package defpackage;
public final class dja implements Runnable {
    public final byte a;
    public final e10 b;

    public dja(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                an.J3(((hia) e10Var.j2).h);
                return;
            default:
                e10Var.requestFocus();
                return;
        }
    }
}
