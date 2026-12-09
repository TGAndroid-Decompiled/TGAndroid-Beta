package defpackage;
public final class mi9 implements Runnable {
    public final byte a;
    public final si9 b;

    public mi9(si9 si9Var, byte b) {
        this.a = b;
        this.b = si9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si9 si9Var = this.b;
        switch (b) {
            case 0:
                ri9 ri9Var = si9Var.a;
                if (ri9Var != null) {
                    ri9Var.t();
                    return;
                }
                return;
            case 1:
                si9Var.c.a(si9Var.r);
                qi9 qi9Var = si9Var.d;
                qi9Var.getClass();
                qi9Var.postRunnable(new pi9(qi9Var, (byte) 1));
                si9Var.d = null;
                return;
            default:
                si9Var.c.q(si9Var.y);
                return;
        }
    }
}
