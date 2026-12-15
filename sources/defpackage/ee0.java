package defpackage;

import java.util.List;
public final class ee0 implements bb4 {
    public final byte a;
    public final s68 b;
    public final cwa c;

    public ee0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new s68(4);
                this.c = new cwa(-1, -1, "image/webp");
                return;
            default:
                this.b = new s68(4);
                this.c = new cwa(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final bb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(cb4 cb4Var, e31 e31Var) {
        byte b = this.a;
        cwa cwaVar = this.c;
        switch (b) {
            case 0:
                return cwaVar.b(cb4Var, e31Var);
            default:
                return cwaVar.b(cb4Var, e31Var);
        }
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        byte b = this.a;
        s68 s68Var = this.b;
        switch (b) {
            case 0:
                yd3 yd3Var = (yd3) cb4Var;
                yd3Var.a(4, false);
                s68Var.K(4);
                yd3Var.f(s68Var.a, 0, 4, false);
                if (s68Var.C() == 1718909296) {
                    s68Var.K(4);
                    yd3Var.f(s68Var.a, 0, 4, false);
                    if (s68Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                s68Var.K(4);
                yd3 yd3Var2 = (yd3) cb4Var;
                yd3Var2.f(s68Var.a, 0, 4, false);
                if (s68Var.C() == 1380533830) {
                    yd3Var2.a(4, false);
                    s68Var.K(4);
                    yd3Var2.f(s68Var.a, 0, 4, false);
                    if (s68Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        cwa cwaVar = this.c;
        switch (b) {
            case 0:
                cwaVar.d(j, j2);
                return;
            default:
                cwaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        byte b = this.a;
        cwa cwaVar = this.c;
        switch (b) {
            case 0:
                cwaVar.f(db4Var);
                return;
            default:
                cwaVar.f(db4Var);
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
