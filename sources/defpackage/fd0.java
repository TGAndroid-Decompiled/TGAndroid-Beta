package defpackage;

import java.util.List;
public final class fd0 implements k94 {
    public final byte a;
    public final n28 b;
    public final lra c;

    public fd0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new n28(4);
                this.c = new lra(-1, -1, "image/webp");
                return;
            default:
                this.b = new n28(4);
                this.c = new lra(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final k94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(l94 l94Var, h21 h21Var) {
        byte b = this.a;
        lra lraVar = this.c;
        switch (b) {
            case 0:
                return lraVar.b(l94Var, h21Var);
            default:
                return lraVar.b(l94Var, h21Var);
        }
    }

    @Override
    public final boolean c(l94 l94Var) {
        byte b = this.a;
        n28 n28Var = this.b;
        switch (b) {
            case 0:
                ic3 ic3Var = (ic3) l94Var;
                ic3Var.a(4, false);
                n28Var.K(4);
                ic3Var.d(n28Var.a, 0, 4, false);
                if (n28Var.C() == 1718909296) {
                    n28Var.K(4);
                    ic3Var.d(n28Var.a, 0, 4, false);
                    if (n28Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                n28Var.K(4);
                ic3 ic3Var2 = (ic3) l94Var;
                ic3Var2.d(n28Var.a, 0, 4, false);
                if (n28Var.C() == 1380533830) {
                    ic3Var2.a(4, false);
                    n28Var.K(4);
                    ic3Var2.d(n28Var.a, 0, 4, false);
                    if (n28Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        lra lraVar = this.c;
        switch (b) {
            case 0:
                lraVar.d(j, j2);
                return;
            default:
                lraVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        mr5 mr5Var = or5.b;
        return de9.e;
    }

    @Override
    public final void f(m94 m94Var) {
        byte b = this.a;
        lra lraVar = this.c;
        switch (b) {
            case 0:
                lraVar.f(m94Var);
                return;
            default:
                lraVar.f(m94Var);
                return;
        }
    }

    @Override
    public final void release() {
        byte b = this.a;
    }

    private final void g() {
    }

    private final void h() {
    }
}
