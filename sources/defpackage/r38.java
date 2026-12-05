package defpackage;
public final class r38 implements Runnable {
    public final byte a;
    public final u38 b;
    public final ey c;

    public r38(u38 u38Var, ey eyVar, byte b) {
        this.a = b;
        this.b = u38Var;
        this.c = eyVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ey eyVar = this.c;
        u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.p(eyVar, true);
                return;
            default:
                u38Var.f.f(new r38(u38Var, eyVar, (byte) 0));
                return;
        }
    }
}
