package defpackage;

import java.util.List;
public final class vd0 implements h94 {
    public final byte a;
    public final n08 b;
    public final fpa c;

    public vd0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new n08(4);
                this.c = new fpa(-1, -1, "image/webp");
                return;
            default:
                this.b = new n08(4);
                this.c = new fpa(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final h94 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(i94 i94Var, v21 v21Var) {
        byte b = this.a;
        fpa fpaVar = this.c;
        switch (b) {
            case 0:
                return fpaVar.b(i94Var, v21Var);
            default:
                return fpaVar.b(i94Var, v21Var);
        }
    }

    @Override
    public final boolean c(i94 i94Var) {
        byte b = this.a;
        n08 n08Var = this.b;
        switch (b) {
            case 0:
                kc3 kc3Var = (kc3) i94Var;
                kc3Var.a(4, false);
                n08Var.K(4);
                kc3Var.d(n08Var.a, 0, 4, false);
                if (n08Var.C() == 1718909296) {
                    n08Var.K(4);
                    kc3Var.d(n08Var.a, 0, 4, false);
                    if (n08Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                n08Var.K(4);
                kc3 kc3Var2 = (kc3) i94Var;
                kc3Var2.d(n08Var.a, 0, 4, false);
                if (n08Var.C() == 1380533830) {
                    kc3Var2.a(4, false);
                    n08Var.K(4);
                    kc3Var2.d(n08Var.a, 0, 4, false);
                    if (n08Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        fpa fpaVar = this.c;
        switch (b) {
            case 0:
                fpaVar.d(j, j2);
                return;
            default:
                fpaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        byte b = this.a;
        fpa fpaVar = this.c;
        switch (b) {
            case 0:
                fpaVar.f(j94Var);
                return;
            default:
                fpaVar.f(j94Var);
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
