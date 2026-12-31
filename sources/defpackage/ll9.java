package defpackage;
public final class ll9 implements Runnable {
    public final byte a;
    public final om9 b;
    public final ac9 c;

    public ll9(om9 om9Var, ac9 ac9Var, byte b) {
        this.a = b;
        this.b = om9Var;
        this.c = ac9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ac9 ac9Var = this.c;
        om9 om9Var = this.b;
        switch (b) {
            case 0:
                om9Var.setItemAnimator(ac9Var);
                return;
            case 1:
                om9Var.setItemAnimator(ac9Var);
                return;
            default:
                om9Var.setItemAnimator(ac9Var);
                return;
        }
    }
}
