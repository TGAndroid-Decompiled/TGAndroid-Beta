package defpackage;

import java.util.List;
public final class f17 implements r17, s17 {
    public final byte a;
    public final x17 b;
    public final int c;

    public f17(x17 x17Var, int i, byte b) {
        this.a = b;
        this.b = x17Var;
        this.c = i;
    }

    @Override
    public final void c(yj8 yj8Var, cz6 cz6Var, List list) {
        byte b = this.a;
        int i = this.c;
        x17 x17Var = this.b;
        switch (b) {
            case 1:
                yj8Var.Z(x17Var.f(cz6Var, yj8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    yj8Var.A0(x17Var.f(cz6Var, yj8Var, i), (lv6) list.get(0));
                    return;
                } else {
                    yj8Var.r0(list, x17Var.f(cz6Var, yj8Var, i), x17Var.f(cz6Var, yj8Var, i + 1));
                    return;
                }
            default:
                yj8Var.Z(x17Var.f(cz6Var, yj8Var, i), list);
                return;
        }
    }

    @Override
    public final void e(yj8 yj8Var, cz6 cz6Var) {
        byte b = this.a;
        int i = this.c;
        x17 x17Var = this.b;
        switch (b) {
            case 0:
                yj8Var.W(x17Var.f(cz6Var, yj8Var, i));
                return;
            default:
                yj8Var.O(x17Var.f(cz6Var, yj8Var, i));
                return;
        }
    }
}
