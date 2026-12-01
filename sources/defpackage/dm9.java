package defpackage;
public final class dm9 implements Runnable {
    public final byte a;
    public final in9 b;
    public final hc9 c;

    public dm9(in9 in9Var, hc9 hc9Var, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = hc9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hc9 hc9Var = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                in9Var.setItemAnimator(hc9Var);
                return;
            case 1:
                in9Var.setItemAnimator(hc9Var);
                return;
            default:
                in9Var.setItemAnimator(hc9Var);
                return;
        }
    }
}
