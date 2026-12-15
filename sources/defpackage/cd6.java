package defpackage;
public final class cd6 implements Runnable {
    public final byte a;
    public final dd6 b;
    public final hd6 c;

    public cd6(dd6 dd6Var, hd6 hd6Var, byte b) {
        this.a = b;
        this.b = dd6Var;
        this.c = hd6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd6 hd6Var = this.c;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                dd6Var.l(hd6Var, false);
                return;
            default:
                dd6Var.l(hd6Var, false);
                return;
        }
    }
}
