package defpackage;
public final class jq9 implements Runnable {
    public final byte a;
    public final mr9 b;
    public final qg9 c;

    public jq9(mr9 mr9Var, qg9 qg9Var, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = qg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qg9 qg9Var = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                mr9Var.setItemAnimator(qg9Var);
                return;
            case 1:
                mr9Var.setItemAnimator(qg9Var);
                return;
            default:
                mr9Var.setItemAnimator(qg9Var);
                return;
        }
    }
}
