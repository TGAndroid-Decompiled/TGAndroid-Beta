package defpackage;
public final class f69 implements Runnable {
    public final byte a;
    public final l69 b;

    public f69(l69 l69Var, byte b) {
        this.a = b;
        this.b = l69Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l69 l69Var = this.b;
        switch (b) {
            case 0:
                l69Var.h0 = true;
                return;
            case 1:
                l69Var.w();
                return;
            default:
                if (!l69Var.n0) {
                    l17 l17Var = l69Var.M;
                    l17Var.getClass();
                    l17Var.p(l69Var);
                    return;
                }
                return;
        }
    }
}
