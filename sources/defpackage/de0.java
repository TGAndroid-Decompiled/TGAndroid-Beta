package defpackage;

import java.util.List;
public final class de0 implements ma4 {
    public final byte a;
    public final z58 b;
    public final xua c;

    public de0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new z58(4);
                this.c = new xua(-1, -1, "image/webp");
                return;
            default:
                this.b = new z58(4);
                this.c = new xua(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final ma4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(na4 na4Var, e31 e31Var) {
        byte b = this.a;
        xua xuaVar = this.c;
        switch (b) {
            case 0:
                return xuaVar.b(na4Var, e31Var);
            default:
                return xuaVar.b(na4Var, e31Var);
        }
    }

    @Override
    public final boolean c(na4 na4Var) {
        byte b = this.a;
        z58 z58Var = this.b;
        switch (b) {
            case 0:
                md3 md3Var = (md3) na4Var;
                md3Var.a(4, false);
                z58Var.K(4);
                md3Var.d(z58Var.a, 0, 4, false);
                if (z58Var.C() == 1718909296) {
                    z58Var.K(4);
                    md3Var.d(z58Var.a, 0, 4, false);
                    if (z58Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                z58Var.K(4);
                md3 md3Var2 = (md3) na4Var;
                md3Var2.d(z58Var.a, 0, 4, false);
                if (z58Var.C() == 1380533830) {
                    md3Var2.a(4, false);
                    z58Var.K(4);
                    md3Var2.d(z58Var.a, 0, 4, false);
                    if (z58Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        xua xuaVar = this.c;
        switch (b) {
            case 0:
                xuaVar.d(j, j2);
                return;
            default:
                xuaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        byte b = this.a;
        xua xuaVar = this.c;
        switch (b) {
            case 0:
                xuaVar.f(oa4Var);
                return;
            default:
                xuaVar.f(oa4Var);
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
