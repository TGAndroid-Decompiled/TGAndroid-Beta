package defpackage;
public final class alb implements Runnable {
    public final byte a;
    public final w26 b;

    public alb(w26 w26Var, byte b) {
        this.a = b;
        this.b = w26Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w26 w26Var = this.b;
        switch (b) {
            case 0:
                w26Var.b();
                return;
            default:
                w26Var.b();
                return;
        }
    }
}
