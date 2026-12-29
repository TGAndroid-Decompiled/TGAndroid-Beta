package defpackage;
public final class av3 implements Runnable {
    public final byte a;
    public final cv3 b;
    public final dv3 c;

    public av3(cv3 cv3Var, dv3 dv3Var, byte b) {
        this.a = b;
        this.b = cv3Var;
        this.c = dv3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dv3 dv3Var = this.c;
        cv3 cv3Var = this.b;
        switch (b) {
            case 0:
                dv3Var.J(cv3Var.a, cv3Var.b);
                return;
            default:
                dv3Var.z(cv3Var.a, cv3Var.b);
                return;
        }
    }
}
