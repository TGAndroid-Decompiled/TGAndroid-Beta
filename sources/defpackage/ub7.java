package defpackage;
public final class ub7 implements Runnable {
    public final byte a;
    public final ac7 b;
    public final px8 c;

    public ub7(ac7 ac7Var, px8 px8Var, byte b) {
        this.a = b;
        this.b = ac7Var;
        this.c = px8Var;
    }

    @Override
    public final void run() {
        wcc wccVar;
        byte b = this.a;
        px8 px8Var = this.c;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ac7Var.p.P(ac7Var.f0(px8Var));
                u90 u90Var = ac7Var.l;
                if (px8Var.q().a(17)) {
                    wccVar = px8Var.y0();
                } else {
                    wccVar = wcc.a;
                }
                u90Var.w(wccVar);
                return;
            default:
                ac7Var.p.P(ac7Var.f0(px8Var));
                return;
        }
    }
}
