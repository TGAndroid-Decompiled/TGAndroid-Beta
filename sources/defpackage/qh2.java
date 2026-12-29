package defpackage;
public final class qh2 implements er6, wwa {
    public final byte a;
    public final rh2 b;

    public qh2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override
    public final boolean b(fr6 fr6Var, boolean z) {
        vh2 vh2Var = this.b.d;
        return vh2Var.q0(vh2Var.a.E(((Integer) fr6Var.getTag()).intValue()), !z, fr6Var);
    }

    @Override
    public final void m(int i) {
        byte b = this.a;
        boolean z = true;
        rh2 rh2Var = this.b;
        switch (b) {
            case 1:
                vh2 vh2Var = rh2Var.d;
                if (vh2Var.r != null) {
                    int i2 = vh2Var.s1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    vh2Var.s1 = i;
                    if (z) {
                        ph2 I0 = vh2Var.I0();
                        vh2Var.N0();
                        vh2Var.L0(I0);
                    }
                    vh2Var.a.g(vh2Var.S0);
                    return;
                }
                return;
            default:
                rh2Var.d.v1 = i + 1;
                return;
        }
    }

    @Override
    public final void o() {
        byte b = this.a;
    }

    private final void a() {
    }

    private final void c() {
    }
}
