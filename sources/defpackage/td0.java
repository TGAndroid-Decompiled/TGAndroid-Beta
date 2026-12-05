package defpackage;

import java.util.List;
public final class td0 implements ea4 {
    public final byte a;
    public final l48 b;
    public final nta c;

    public td0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new l48(4);
                this.c = new nta(-1, -1, "image/webp");
                return;
            default:
                this.b = new l48(4);
                this.c = new nta(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final ea4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(fa4 fa4Var, u21 u21Var) {
        byte b = this.a;
        nta ntaVar = this.c;
        switch (b) {
            case 0:
                return ntaVar.b(fa4Var, u21Var);
            default:
                return ntaVar.b(fa4Var, u21Var);
        }
    }

    @Override
    public final boolean c(fa4 fa4Var) {
        byte b = this.a;
        l48 l48Var = this.b;
        switch (b) {
            case 0:
                bd3 bd3Var = (bd3) fa4Var;
                bd3Var.a(4, false);
                l48Var.K(4);
                bd3Var.d(l48Var.a, 0, 4, false);
                if (l48Var.C() == 1718909296) {
                    l48Var.K(4);
                    bd3Var.d(l48Var.a, 0, 4, false);
                    if (l48Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                l48Var.K(4);
                bd3 bd3Var2 = (bd3) fa4Var;
                bd3Var2.d(l48Var.a, 0, 4, false);
                if (l48Var.C() == 1380533830) {
                    bd3Var2.a(4, false);
                    l48Var.K(4);
                    bd3Var2.d(l48Var.a, 0, 4, false);
                    if (l48Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        nta ntaVar = this.c;
        switch (b) {
            case 0:
                ntaVar.d(j, j2);
                return;
            default:
                ntaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        ps5 ps5Var = rs5.b;
        return yf9.e;
    }

    @Override
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        nta ntaVar = this.c;
        switch (b) {
            case 0:
                ntaVar.f(ga4Var);
                return;
            default:
                ntaVar.f(ga4Var);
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
