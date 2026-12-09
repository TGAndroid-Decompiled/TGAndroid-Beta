package defpackage;
public final class vh2 implements ip6, jva {
    public final byte a;
    public final wh2 b;

    public vh2(wh2 wh2Var, byte b) {
        this.a = b;
        this.b = wh2Var;
    }

    @Override
    public final boolean c(jp6 jp6Var, boolean z) {
        ai2 ai2Var = this.b.d;
        return ai2Var.i0(ai2Var.a.E(((Integer) jp6Var.getTag()).intValue()), !z, jp6Var);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        boolean z = true;
        wh2 wh2Var = this.b;
        switch (b) {
            case 1:
                ai2 ai2Var = wh2Var.d;
                if (ai2Var.r != null) {
                    int i2 = ai2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    ai2Var.p1 = i;
                    if (z) {
                        uh2 A0 = ai2Var.A0();
                        ai2Var.F0();
                        ai2Var.D0(A0);
                    }
                    ai2Var.a.g(ai2Var.P0);
                    return;
                }
                return;
            default:
                wh2Var.d.s1 = i + 1;
                return;
        }
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void b() {
    }
}
