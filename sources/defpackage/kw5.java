package defpackage;
public final class kw5 implements Runnable {
    public final byte a;
    public final nw5 b;

    public kw5(nw5 nw5Var, byte b) {
        this.a = b;
        this.b = nw5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nw5 nw5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = nw5Var.A;
                if (e21Var != null) {
                    nw5Var.a.g(e21Var);
                    nw5Var.A = null;
                    return;
                }
                return;
            default:
                nw5Var.a(null, true, null);
                return;
        }
    }
}
