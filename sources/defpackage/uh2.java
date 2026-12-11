package defpackage;
public final class uh2 implements hp6, dva {
    public final byte a;
    public final vh2 b;

    public uh2(vh2 vh2Var, byte b) {
        this.a = b;
        this.b = vh2Var;
    }

    @Override
    public final boolean c(ip6 ip6Var, boolean z) {
        zh2 zh2Var = this.b.d;
        return zh2Var.j0(zh2Var.a.E(((Integer) ip6Var.getTag()).intValue()), !z, ip6Var);
    }

    @Override
    public final void k(int i) {
        byte b = this.a;
        boolean z = true;
        vh2 vh2Var = this.b;
        switch (b) {
            case 1:
                zh2 zh2Var = vh2Var.d;
                if (zh2Var.r != null) {
                    int i2 = zh2Var.p1;
                    if ((i2 <= 0 || i != 0) && (i2 != 0 || i <= 0)) {
                        z = false;
                    }
                    zh2Var.p1 = i;
                    if (z) {
                        th2 B0 = zh2Var.B0();
                        zh2Var.G0();
                        zh2Var.E0(B0);
                    }
                    zh2Var.a.g(zh2Var.P0);
                    return;
                }
                return;
            default:
                vh2Var.d.s1 = i + 1;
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
