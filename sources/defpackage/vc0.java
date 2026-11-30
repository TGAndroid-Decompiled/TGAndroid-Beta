package defpackage;

import java.util.List;
public final class vc0 implements n84 {
    public final byte a;
    public final b08 b;
    public final xoa c;

    public vc0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new b08(4);
                this.c = new xoa(-1, -1, "image/webp");
                return;
            default:
                this.b = new b08(4);
                this.c = new xoa(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final n84 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(o84 o84Var, w11 w11Var) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                return xoaVar.b(o84Var, w11Var);
            default:
                return xoaVar.b(o84Var, w11Var);
        }
    }

    @Override
    public final boolean c(o84 o84Var) {
        byte b = this.a;
        b08 b08Var = this.b;
        switch (b) {
            case 0:
                lb3 lb3Var = (lb3) o84Var;
                lb3Var.a(4, false);
                b08Var.K(4);
                lb3Var.d(b08Var.a, 0, 4, false);
                if (b08Var.C() == 1718909296) {
                    b08Var.K(4);
                    lb3Var.d(b08Var.a, 0, 4, false);
                    if (b08Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                b08Var.K(4);
                lb3 lb3Var2 = (lb3) o84Var;
                lb3Var2.d(b08Var.a, 0, 4, false);
                if (b08Var.C() == 1380533830) {
                    lb3Var2.a(4, false);
                    b08Var.K(4);
                    lb3Var2.d(b08Var.a, 0, 4, false);
                    if (b08Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                xoaVar.d(j, j2);
                return;
            default:
                xoaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        byte b = this.a;
        xoa xoaVar = this.c;
        switch (b) {
            case 0:
                xoaVar.f(p84Var);
                return;
            default:
                xoaVar.f(p84Var);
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
