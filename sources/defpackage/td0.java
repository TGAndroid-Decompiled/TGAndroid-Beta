package defpackage;

import java.util.List;
public final class td0 implements fa4 {
    public final byte a;
    public final d38 b;
    public final bsa c;

    public td0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new d38(4);
                this.c = new bsa(-1, -1, "image/webp");
                return;
            default:
                this.b = new d38(4);
                this.c = new bsa(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final fa4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(ga4 ga4Var, u21 u21Var) {
        byte b = this.a;
        bsa bsaVar = this.c;
        switch (b) {
            case 0:
                return bsaVar.b(ga4Var, u21Var);
            default:
                return bsaVar.b(ga4Var, u21Var);
        }
    }

    @Override
    public final boolean c(ga4 ga4Var) {
        byte b = this.a;
        d38 d38Var = this.b;
        switch (b) {
            case 0:
                cd3 cd3Var = (cd3) ga4Var;
                cd3Var.a(4, false);
                d38Var.K(4);
                cd3Var.d(d38Var.a, 0, 4, false);
                if (d38Var.C() == 1718909296) {
                    d38Var.K(4);
                    cd3Var.d(d38Var.a, 0, 4, false);
                    if (d38Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                d38Var.K(4);
                cd3 cd3Var2 = (cd3) ga4Var;
                cd3Var2.d(d38Var.a, 0, 4, false);
                if (d38Var.C() == 1380533830) {
                    cd3Var2.a(4, false);
                    d38Var.K(4);
                    cd3Var2.d(d38Var.a, 0, 4, false);
                    if (d38Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        bsa bsaVar = this.c;
        switch (b) {
            case 0:
                bsaVar.d(j, j2);
                return;
            default:
                bsaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        is5 is5Var = ks5.b;
        return te9.e;
    }

    @Override
    public final void f(ha4 ha4Var) {
        byte b = this.a;
        bsa bsaVar = this.c;
        switch (b) {
            case 0:
                bsaVar.f(ha4Var);
                return;
            default:
                bsaVar.f(ha4Var);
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
