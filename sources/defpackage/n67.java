package defpackage;

import java.util.List;
public final class n67 implements z67, a77 {
    public final byte a;
    public final f77 b;
    public final int c;

    public n67(f77 f77Var, int i, byte b) {
        this.a = b;
        this.b = f77Var;
        this.c = i;
    }

    @Override
    public final void a(sq8 sq8Var, j47 j47Var, List list) {
        byte b = this.a;
        int i = this.c;
        f77 f77Var = this.b;
        switch (b) {
            case 1:
                sq8Var.Z(f77Var.f(j47Var, sq8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    sq8Var.A0(f77Var.f(j47Var, sq8Var, i), (u07) list.get(0));
                    return;
                } else {
                    sq8Var.r0(list, f77Var.f(j47Var, sq8Var, i), f77Var.f(j47Var, sq8Var, i + 1));
                    return;
                }
            default:
                sq8Var.Z(f77Var.f(j47Var, sq8Var, i), list);
                return;
        }
    }

    @Override
    public final void d(sq8 sq8Var, j47 j47Var) {
        byte b = this.a;
        int i = this.c;
        f77 f77Var = this.b;
        switch (b) {
            case 0:
                sq8Var.W(f77Var.f(j47Var, sq8Var, i));
                return;
            default:
                sq8Var.O(f77Var.f(j47Var, sq8Var, i));
                return;
        }
    }
}
