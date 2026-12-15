package defpackage;

import java.util.List;
public final class ee0 implements cb4 {
    public final byte a;
    public final v68 b;
    public final fwa c;

    public ee0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new v68(4);
                this.c = new fwa(-1, -1, "image/webp");
                return;
            default:
                this.b = new v68(4);
                this.c = new fwa(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final cb4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(db4 db4Var, e31 e31Var) {
        byte b = this.a;
        fwa fwaVar = this.c;
        switch (b) {
            case 0:
                return fwaVar.b(db4Var, e31Var);
            default:
                return fwaVar.b(db4Var, e31Var);
        }
    }

    @Override
    public final boolean c(db4 db4Var) {
        byte b = this.a;
        v68 v68Var = this.b;
        switch (b) {
            case 0:
                yd3 yd3Var = (yd3) db4Var;
                yd3Var.a(4, false);
                v68Var.K(4);
                yd3Var.f(v68Var.a, 0, 4, false);
                if (v68Var.C() == 1718909296) {
                    v68Var.K(4);
                    yd3Var.f(v68Var.a, 0, 4, false);
                    if (v68Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                v68Var.K(4);
                yd3 yd3Var2 = (yd3) db4Var;
                yd3Var2.f(v68Var.a, 0, 4, false);
                if (v68Var.C() == 1380533830) {
                    yd3Var2.a(4, false);
                    v68Var.K(4);
                    yd3Var2.f(v68Var.a, 0, 4, false);
                    if (v68Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        fwa fwaVar = this.c;
        switch (b) {
            case 0:
                fwaVar.d(j, j2);
                return;
            default:
                fwaVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        zu5 zu5Var = bv5.b;
        return li9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        fwa fwaVar = this.c;
        switch (b) {
            case 0:
                fwaVar.f(eb4Var);
                return;
            default:
                fwaVar.f(eb4Var);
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
