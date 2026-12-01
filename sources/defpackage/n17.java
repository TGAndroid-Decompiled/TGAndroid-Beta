package defpackage;
public final class n17 implements Runnable {
    public final byte a;
    public final t17 b;
    public final al8 c;

    public n17(t17 t17Var, al8 al8Var, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = al8Var;
    }

    @Override
    public final void run() {
        zwb zwbVar;
        byte b = this.a;
        al8 al8Var = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.p.U(t17Var.f0(al8Var));
                k70 k70Var = t17Var.l;
                if (al8Var.q().a(17)) {
                    zwbVar = al8Var.y0();
                } else {
                    zwbVar = zwb.a;
                }
                k70Var.w(zwbVar);
                return;
            default:
                t17Var.p.U(t17Var.f0(al8Var));
                return;
        }
    }
}
