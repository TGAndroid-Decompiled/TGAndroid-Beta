package defpackage;
public final class ja5 implements Runnable {
    public final byte a;
    public final k44 b;
    public final int c;

    public ja5(k44 k44Var, int i, byte b) {
        this.a = b;
        this.b = k44Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        k44 k44Var = this.b;
        switch (b) {
            case 0:
                h87 h87Var = ((la5) ((re3) k44Var.f).d).d;
                if (h87Var != null) {
                    h87Var.j(i);
                    return;
                }
                return;
            default:
                h87 h87Var2 = ((la5) ((re3) k44Var.f).d).d;
                if (h87Var2 != null) {
                    h87Var2.k(i);
                    return;
                }
                return;
        }
    }
}
