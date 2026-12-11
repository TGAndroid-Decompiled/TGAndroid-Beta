package defpackage;
public final class q38 implements Runnable {
    public final byte a;
    public final m48 b;
    public final ex9 c;

    public q38(m48 m48Var, ex9 ex9Var, byte b) {
        this.a = b;
        this.b = m48Var;
        this.c = ex9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ex9 ex9Var = this.c;
        m48 m48Var = this.b;
        switch (b) {
            case 0:
                m48Var.x0(ex9Var, true);
                return;
            default:
                m48Var.v0(ex9Var);
                return;
        }
    }
}
