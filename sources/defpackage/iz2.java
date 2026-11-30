package defpackage;
public final class iz2 implements Runnable {
    public final byte a;
    public final bd1 b;
    public final v09 c;

    public iz2(bd1 bd1Var, v09 v09Var, byte b) {
        this.a = b;
        this.b = bd1Var;
        this.c = v09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v09 v09Var = this.c;
        bd1 bd1Var = this.b;
        switch (b) {
            case 0:
                bd1Var.a(v09Var);
                return;
            default:
                bd1Var.a(v09Var);
                return;
        }
    }
}
