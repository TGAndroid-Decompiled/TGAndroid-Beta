package defpackage;
public final class es9 implements Runnable {
    public final byte a;
    public final ht9 b;
    public final li9 c;

    public es9(ht9 ht9Var, li9 li9Var, byte b) {
        this.a = b;
        this.b = ht9Var;
        this.c = li9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        li9 li9Var = this.c;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                ht9Var.setItemAnimator(li9Var);
                return;
            case 1:
                ht9Var.setItemAnimator(li9Var);
                return;
            default:
                ht9Var.setItemAnimator(li9Var);
                return;
        }
    }
}
