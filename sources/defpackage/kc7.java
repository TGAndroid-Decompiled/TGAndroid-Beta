package defpackage;

import java.util.List;
public final class kc7 implements wc7, xc7 {
    public final byte a;
    public final cd7 b;
    public final int c;

    public kc7(cd7 cd7Var, int i, byte b) {
        this.a = b;
        this.b = cd7Var;
        this.c = i;
    }

    @Override
    public final void a(px8 px8Var, ha7 ha7Var, List list) {
        byte b = this.a;
        int i = this.c;
        cd7 cd7Var = this.b;
        switch (b) {
            case 1:
                px8Var.Z(cd7Var.f(ha7Var, px8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    px8Var.A0(cd7Var.f(ha7Var, px8Var, i), (s67) list.get(0));
                    return;
                } else {
                    px8Var.r0(list, cd7Var.f(ha7Var, px8Var, i), cd7Var.f(ha7Var, px8Var, i + 1));
                    return;
                }
            default:
                px8Var.Z(cd7Var.f(ha7Var, px8Var, i), list);
                return;
        }
    }

    @Override
    public final void g(px8 px8Var, ha7 ha7Var) {
        byte b = this.a;
        int i = this.c;
        cd7 cd7Var = this.b;
        switch (b) {
            case 0:
                px8Var.W(cd7Var.f(ha7Var, px8Var, i));
                return;
            default:
                px8Var.O(cd7Var.f(ha7Var, px8Var, i));
                return;
        }
    }
}
