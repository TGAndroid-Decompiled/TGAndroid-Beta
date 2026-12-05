package defpackage;
public final class ji4 implements Runnable {
    public final byte a;
    public final li4 b;

    public ji4(li4 li4Var, byte b) {
        this.a = b;
        this.b = li4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        li4 li4Var = this.b;
        switch (b) {
            case 0:
                li4Var.d();
                return;
            case 1:
                li4Var.a();
                return;
            default:
                li4Var.b(li4Var.E);
                return;
        }
    }
}
