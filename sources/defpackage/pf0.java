package defpackage;

import java.util.List;
public final class pf0 implements tf4 {
    public final byte a;
    public final ye8 b;
    public final x5b c;

    public pf0(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new ye8(4);
                this.c = new x5b(-1, -1, "image/webp");
                return;
            default:
                this.b = new ye8(4);
                this.c = new x5b(-1, -1, "image/avif");
                return;
        }
    }

    @Override
    public final tf4 a() {
        byte b = this.a;
        return this;
    }

    @Override
    public final int b(uf4 uf4Var, w41 w41Var) {
        byte b = this.a;
        x5b x5bVar = this.c;
        switch (b) {
            case 0:
                return x5bVar.b(uf4Var, w41Var);
            default:
                return x5bVar.b(uf4Var, w41Var);
        }
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        byte b = this.a;
        ye8 ye8Var = this.b;
        switch (b) {
            case 0:
                xg3 xg3Var = (xg3) uf4Var;
                xg3Var.a(4, false);
                ye8Var.K(4);
                xg3Var.h(ye8Var.a, 0, 4, false);
                if (ye8Var.C() == 1718909296) {
                    ye8Var.K(4);
                    xg3Var.h(ye8Var.a, 0, 4, false);
                    if (ye8Var.C() == 1635150182) {
                        return true;
                    }
                }
                return false;
            default:
                ye8Var.K(4);
                xg3 xg3Var2 = (xg3) uf4Var;
                xg3Var2.h(ye8Var.a, 0, 4, false);
                if (ye8Var.C() == 1380533830) {
                    xg3Var2.a(4, false);
                    ye8Var.K(4);
                    xg3Var2.h(ye8Var.a, 0, 4, false);
                    if (ye8Var.C() == 1464156752) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void d(long j, long j2) {
        byte b = this.a;
        x5b x5bVar = this.c;
        switch (b) {
            case 0:
                x5bVar.d(j, j2);
                return;
            default:
                x5bVar.d(j, j2);
                return;
        }
    }

    @Override
    public final List e() {
        byte b = this.a;
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        byte b = this.a;
        x5b x5bVar = this.c;
        switch (b) {
            case 0:
                x5bVar.f(vf4Var);
                return;
            default:
                x5bVar.f(vf4Var);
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
