package defpackage;
public final class gq9 implements Runnable {
    public final byte a;
    public final jr9 b;
    public final ng9 c;

    public gq9(jr9 jr9Var, ng9 ng9Var, byte b) {
        this.a = b;
        this.b = jr9Var;
        this.c = ng9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ng9 ng9Var = this.c;
        jr9 jr9Var = this.b;
        switch (b) {
            case 0:
                jr9Var.setItemAnimator(ng9Var);
                return;
            case 1:
                jr9Var.setItemAnimator(ng9Var);
                return;
            default:
                jr9Var.setItemAnimator(ng9Var);
                return;
        }
    }
}
