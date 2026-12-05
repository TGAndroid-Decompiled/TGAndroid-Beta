package defpackage;

import java.util.List;
public final class i37 implements u37, v37 {
    public final byte a;
    public final a47 b;
    public final int c;

    public i37(a47 a47Var, int i, byte b) {
        this.a = b;
        this.b = a47Var;
        this.c = i;
    }

    @Override
    public final void c(bn8 bn8Var, f17 f17Var, List list) {
        byte b = this.a;
        int i = this.c;
        a47 a47Var = this.b;
        switch (b) {
            case 1:
                bn8Var.Z(a47Var.f(f17Var, bn8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    bn8Var.A0(a47Var.f(f17Var, bn8Var, i), (nx6) list.get(0));
                    return;
                } else {
                    bn8Var.r0(list, a47Var.f(f17Var, bn8Var, i), a47Var.f(f17Var, bn8Var, i + 1));
                    return;
                }
            default:
                bn8Var.Z(a47Var.f(f17Var, bn8Var, i), list);
                return;
        }
    }

    @Override
    public final void d(bn8 bn8Var, f17 f17Var) {
        byte b = this.a;
        int i = this.c;
        a47 a47Var = this.b;
        switch (b) {
            case 0:
                bn8Var.W(a47Var.f(f17Var, bn8Var, i));
                return;
            default:
                bn8Var.O(a47Var.f(f17Var, bn8Var, i));
                return;
        }
    }
}
