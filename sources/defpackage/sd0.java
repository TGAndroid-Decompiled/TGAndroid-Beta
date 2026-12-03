package defpackage;

import java.util.List;
public final class sd0 implements ea4 {
    public final byte a;
    public final c38 b;
    public final asa c;

    public sd0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new c38(4);
                this.c = new asa(-1, -1, "image/webp");
                return;
            default:
                this.b = new c38(4);
                this.c = new asa(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final ea4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(fa4 fa4Var, t21 t21Var) {
        byte b = this.a;
        asa asaVar = this.c;
        switch (b) {
            case 0:
                return asaVar.b(fa4Var, t21Var);
            default:
                return asaVar.b(fa4Var, t21Var);
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        byte b = this.a;
        c38 c38Var = this.b;
        switch (b) {
            case 0:
                bd3 bd3Var = (bd3) fa4Var;
                bd3Var.a(4, false);
                c38Var.K(4);
                bd3Var.d(c38Var.a, 0, 4, false);
                if (c38Var.C() == 1718909296) {
                    c38Var.K(4);
                    bd3Var.d(c38Var.a, 0, 4, false);
                    if (c38Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                c38Var.K(4);
                bd3 bd3Var2 = (bd3) fa4Var;
                bd3Var2.d(c38Var.a, 0, 4, false);
                if (c38Var.C() == 1380533830) {
                    bd3Var2.a(4, false);
                    c38Var.K(4);
                    bd3Var2.d(c38Var.a, 0, 4, false);
                    if (c38Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        asa asaVar = this.c;
        switch (b) {
            case 0:
                asaVar.d(j, j2);
                return;
            default:
                asaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        gs5 gs5Var = is5.b;
        return se9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        asa asaVar = this.c;
        switch (b) {
            case 0:
                asaVar.f(ga4Var);
                return;
            default:
                asaVar.f(ga4Var);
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
