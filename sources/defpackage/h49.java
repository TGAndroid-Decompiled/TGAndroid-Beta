package defpackage;
public final class h49 implements Runnable {
    public final byte a;
    public final n49 b;

    public h49(n49 n49Var, byte b) {
        this.a = b;
        this.b = n49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n49 n49Var = this.b;
        switch (b) {
            case 0:
                n49Var.e0 = true;
                return;
            case 1:
                n49Var.v();
                return;
            default:
                if (!n49Var.k0) {
                    pz6 pz6Var = n49Var.J;
                    pz6Var.getClass();
                    pz6Var.o(n49Var);
                    return;
                }
                return;
        }
    }
}
