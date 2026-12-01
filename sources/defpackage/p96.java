package defpackage;
public final class p96 implements Runnable {
    public final byte a;
    public final q96 b;
    public final u96 c;

    public p96(q96 q96Var, u96 u96Var, byte b) {
        this.a = b;
        this.b = q96Var;
        this.c = u96Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u96 u96Var = this.c;
        q96 q96Var = this.b;
        switch (b) {
            case 0:
                q96Var.l(u96Var, false);
                return;
            default:
                q96Var.l(u96Var, false);
                return;
        }
    }
}
