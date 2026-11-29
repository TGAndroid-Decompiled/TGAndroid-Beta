package defpackage;
public final class d59 implements Runnable {
    public final byte a;
    public final jp0 b;
    public final t49 c;

    public d59(jp0 jp0Var, t49 t49Var, byte b) {
        this.a = b;
        this.b = jp0Var;
        this.c = t49Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t49 t49Var = this.c;
        jp0 jp0Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new d59(jp0Var, t49Var, (byte) 1));
                return;
            default:
                jp0Var.removeView(t49Var);
                return;
        }
    }
}
