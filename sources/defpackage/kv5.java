package defpackage;
public final class kv5 implements Runnable {
    public final byte a;
    public final nv5 b;

    public kv5(nv5 nv5Var, byte b) {
        this.a = b;
        this.b = nv5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nv5 nv5Var = this.b;
        switch (b) {
            case 0:
                e21 e21Var = nv5Var.A;
                if (e21Var != null) {
                    nv5Var.a.g(e21Var);
                    nv5Var.A = null;
                    return;
                }
                return;
            default:
                nv5Var.a(null, true, null);
                return;
        }
    }
}
