package defpackage;

import java.util.List;
public final class vb7 implements hc7, ic7 {
    public final byte a;
    public final nc7 b;
    public final int c;

    public vb7(nc7 nc7Var, int i, byte b) {
        this.a = b;
        this.b = nc7Var;
        this.c = i;
    }

    @Override
    public final void a(pw8 pw8Var, s97 s97Var, List list) {
        byte b = this.a;
        int i = this.c;
        nc7 nc7Var = this.b;
        switch (b) {
            case 1:
                pw8Var.Z(nc7Var.f(s97Var, pw8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    pw8Var.A0(nc7Var.f(s97Var, pw8Var, i), (d67) list.get(0));
                    return;
                } else {
                    pw8Var.r0(list, nc7Var.f(s97Var, pw8Var, i), nc7Var.f(s97Var, pw8Var, i + 1));
                    return;
                }
            default:
                pw8Var.Z(nc7Var.f(s97Var, pw8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(pw8 pw8Var, s97 s97Var) {
        byte b = this.a;
        int i = this.c;
        nc7 nc7Var = this.b;
        switch (b) {
            case 0:
                pw8Var.W(nc7Var.f(s97Var, pw8Var, i));
                return;
            default:
                pw8Var.O(nc7Var.f(s97Var, pw8Var, i));
                return;
        }
    }
}
