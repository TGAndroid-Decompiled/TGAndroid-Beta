package defpackage;
public final class o76 implements Runnable {
    public final byte a;
    public final p76 b;
    public final t76 c;

    public o76(p76 p76Var, t76 t76Var, byte b) {
        this.a = b;
        this.b = p76Var;
        this.c = t76Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t76 t76Var = this.c;
        p76 p76Var = this.b;
        switch (b) {
            case 0:
                p76Var.l(t76Var, false);
                return;
            default:
                p76Var.l(t76Var, false);
                return;
        }
    }
}
