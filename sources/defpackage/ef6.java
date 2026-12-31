package defpackage;
public final class ef6 implements Runnable {
    public final byte a;
    public final vv5 b;
    public final nf6 c;

    public ef6(vv5 vv5Var, nf6 nf6Var, byte b) {
        this.a = b;
        this.b = vv5Var;
        this.c = nf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nf6 nf6Var = this.c;
        vv5 vv5Var = this.b;
        switch (b) {
            case 0:
                vv5Var.run();
                nf6Var.a();
                return;
            default:
                vv5Var.run();
                nf6Var.a();
                return;
        }
    }
}
