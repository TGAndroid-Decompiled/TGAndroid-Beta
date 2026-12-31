package defpackage;

import java.util.List;
public final class pe0 implements w94 {
    public final byte a;
    public final h48 b;
    public final spa c;

    public pe0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new h48(4);
                this.c = new spa(-1, -1, "image/webp");
                return;
            default:
                this.b = new h48(4);
                this.c = new spa(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final w94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(x94 x94Var, d31 d31Var) {
        byte b = this.a;
        spa spaVar = this.c;
        switch (b) {
            case 0:
                return spaVar.b(x94Var, d31Var);
            default:
                return spaVar.b(x94Var, d31Var);
        }
    }

    @Override
    public final boolean c(x94 x94Var) {
        byte b = this.a;
        h48 h48Var = this.b;
        switch (b) {
            case 0:
                ec3 ec3Var = (ec3) x94Var;
                ec3Var.a(4, false);
                h48Var.K(4);
                ec3Var.f(h48Var.a, 0, 4, false);
                if (h48Var.C() == 1718909296) {
                    h48Var.K(4);
                    ec3Var.f(h48Var.a, 0, 4, false);
                    if (h48Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                h48Var.K(4);
                ec3 ec3Var2 = (ec3) x94Var;
                ec3Var2.f(h48Var.a, 0, 4, false);
                if (h48Var.C() == 1380533830) {
                    ec3Var2.a(4, false);
                    h48Var.K(4);
                    ec3Var2.f(h48Var.a, 0, 4, false);
                    if (h48Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        spa spaVar = this.c;
        switch (b) {
            case 0:
                spaVar.d(j, j2);
                return;
            default:
                spaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        mp4 mp4Var = vr5.b;
        return wd9.e;
    }

    @Override
    public final void f(y94 y94Var) {
        byte b = this.a;
        spa spaVar = this.c;
        switch (b) {
            case 0:
                spaVar.f(y94Var);
                return;
            default:
                spaVar.f(y94Var);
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
