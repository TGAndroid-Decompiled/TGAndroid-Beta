package defpackage;

import java.util.List;
public final class nf0 implements mf4 {
    public final byte a;
    public final te8 b;
    public final q5b c;

    public nf0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new te8(4);
                this.c = new q5b(-1, -1, "image/webp");
                return;
            default:
                this.b = new te8(4);
                this.c = new q5b(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final mf4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(nf4 nf4Var, q41 q41Var) {
        byte b = this.a;
        q5b q5bVar = this.c;
        switch (b) {
            case 0:
                return q5bVar.b(nf4Var, q41Var);
            default:
                return q5bVar.b(nf4Var, q41Var);
        }
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        byte b = this.a;
        te8 te8Var = this.b;
        switch (b) {
            case 0:
                pg3 pg3Var = (pg3) nf4Var;
                pg3Var.a(4, false);
                te8Var.K(4);
                pg3Var.e(te8Var.a, 0, 4, false);
                if (te8Var.C() == 1718909296) {
                    te8Var.K(4);
                    pg3Var.e(te8Var.a, 0, 4, false);
                    if (te8Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                te8Var.K(4);
                pg3 pg3Var2 = (pg3) nf4Var;
                pg3Var2.e(te8Var.a, 0, 4, false);
                if (te8Var.C() == 1380533830) {
                    pg3Var2.a(4, false);
                    te8Var.K(4);
                    pg3Var2.e(te8Var.a, 0, 4, false);
                    if (te8Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        q5b q5bVar = this.c;
        switch (b) {
            case 0:
                q5bVar.d(j, j2);
                return;
            default:
                q5bVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        byte b = this.a;
        q5b q5bVar = this.c;
        switch (b) {
            case 0:
                q5bVar.f(of4Var);
                return;
            default:
                q5bVar.f(of4Var);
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
