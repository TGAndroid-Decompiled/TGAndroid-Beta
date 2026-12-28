package defpackage;

import java.util.List;
public final class ue0 implements wb4 {
    public final byte a;
    public final z68 b;
    public final pua c;

    public ue0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new z68(4);
                this.c = new pua(-1, -1, "image/webp");
                return;
            default:
                this.b = new z68(4);
                this.c = new pua(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final wb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(xb4 xb4Var, o31 o31Var) {
        byte b = this.a;
        pua puaVar = this.c;
        switch (b) {
            case 0:
                return puaVar.b(xb4Var, o31Var);
            default:
                return puaVar.b(xb4Var, o31Var);
        }
    }

    @Override
    public final boolean c(xb4 xb4Var) {
        byte b = this.a;
        z68 z68Var = this.b;
        switch (b) {
            case 0:
                sd3 sd3Var = (sd3) xb4Var;
                sd3Var.a(4, false);
                z68Var.K(4);
                sd3Var.i(z68Var.a, 0, 4, false);
                if (z68Var.C() == 1718909296) {
                    z68Var.K(4);
                    sd3Var.i(z68Var.a, 0, 4, false);
                    if (z68Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                z68Var.K(4);
                sd3 sd3Var2 = (sd3) xb4Var;
                sd3Var2.i(z68Var.a, 0, 4, false);
                if (z68Var.C() == 1380533830) {
                    sd3Var2.a(4, false);
                    z68Var.K(4);
                    sd3Var2.i(z68Var.a, 0, 4, false);
                    if (z68Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        pua puaVar = this.c;
        switch (b) {
            case 0:
                puaVar.d(j, j2);
                return;
            default:
                puaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        byte b = this.a;
        pua puaVar = this.c;
        switch (b) {
            case 0:
                puaVar.f(yb4Var);
                return;
            default:
                puaVar.f(yb4Var);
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
