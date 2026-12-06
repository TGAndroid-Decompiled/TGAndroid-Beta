package defpackage;
public final class jh9 implements Runnable {
    public final byte a;
    public final ph9 b;

    public jh9(ph9 ph9Var, byte b) {
        this.a = b;
        this.b = ph9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ph9 ph9Var = this.b;
        switch (b) {
            case 0:
                oh9 oh9Var = ph9Var.a;
                if (oh9Var != null) {
                    oh9Var.p();
                    return;
                }
                return;
            case 1:
                ph9Var.c.a(ph9Var.r);
                nh9 nh9Var = ph9Var.d;
                nh9Var.getClass();
                nh9Var.postRunnable(new mh9(nh9Var, (byte) 1));
                ph9Var.d = null;
                return;
            default:
                ph9Var.c.q(ph9Var.y);
                return;
        }
    }
}
