package defpackage;

import java.util.List;
public final class cc7 implements oc7, pc7 {
    public final byte a;
    public final uc7 b;
    public final int c;

    public cc7(uc7 uc7Var, int i, byte b) {
        this.a = b;
        this.b = uc7Var;
        this.c = i;
    }

    @Override
    public final void a(kx8 kx8Var, z97 z97Var, List list) {
        byte b = this.a;
        int i = this.c;
        uc7 uc7Var = this.b;
        switch (b) {
            case 1:
                kx8Var.Z(uc7Var.f(z97Var, kx8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    kx8Var.A0(uc7Var.f(z97Var, kx8Var, i), (l67) list.get(0));
                    return;
                } else {
                    kx8Var.r0(list, uc7Var.f(z97Var, kx8Var, i), uc7Var.f(z97Var, kx8Var, i + 1));
                    return;
                }
            default:
                kx8Var.Z(uc7Var.f(z97Var, kx8Var, i), list);
                return;
        }
    }

    @Override
    public final void g(kx8 kx8Var, z97 z97Var) {
        byte b = this.a;
        int i = this.c;
        uc7 uc7Var = this.b;
        switch (b) {
            case 0:
                kx8Var.W(uc7Var.f(z97Var, kx8Var, i));
                return;
            default:
                kx8Var.O(uc7Var.f(z97Var, kx8Var, i));
                return;
        }
    }
}
