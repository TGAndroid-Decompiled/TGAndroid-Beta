package defpackage;
public final class ck9 implements Runnable {
    public final byte a;
    public final hl9 b;
    public final fa9 c;

    public ck9(hl9 hl9Var, fa9 fa9Var, byte b) {
        this.a = b;
        this.b = hl9Var;
        this.c = fa9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fa9 fa9Var = this.c;
        hl9 hl9Var = this.b;
        switch (b) {
            case 0:
                hl9Var.setItemAnimator(fa9Var);
                return;
            case 1:
                hl9Var.setItemAnimator(fa9Var);
                return;
            default:
                hl9Var.setItemAnimator(fa9Var);
                return;
        }
    }
}
