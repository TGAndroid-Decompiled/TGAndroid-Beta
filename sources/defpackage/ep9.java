package defpackage;
public final class ep9 implements Runnable {
    public final byte a;
    public final jq9 b;
    public final rf9 c;

    public ep9(jq9 jq9Var, rf9 rf9Var, byte b) {
        this.a = b;
        this.b = jq9Var;
        this.c = rf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rf9 rf9Var = this.c;
        jq9 jq9Var = this.b;
        switch (b) {
            case 0:
                jq9Var.setItemAnimator(rf9Var);
                return;
            case 1:
                jq9Var.setItemAnimator(rf9Var);
                return;
            default:
                jq9Var.setItemAnimator(rf9Var);
                return;
        }
    }
}
