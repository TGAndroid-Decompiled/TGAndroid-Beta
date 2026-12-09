package defpackage;

import java.util.List;
public final class s47 implements e57, f57 {
    public final byte a;
    public final k57 b;
    public final int c;

    public s47(k57 k57Var, int i, byte b) {
        this.a = b;
        this.b = k57Var;
        this.c = i;
    }

    @Override
    public final void b(po8 po8Var, p27 p27Var, List list) {
        byte b = this.a;
        int i = this.c;
        k57 k57Var = this.b;
        switch (b) {
            case 1:
                po8Var.Z(k57Var.f(p27Var, po8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    po8Var.A0(k57Var.f(p27Var, po8Var, i), (yy6) list.get(0));
                    return;
                } else {
                    po8Var.r0(list, k57Var.f(p27Var, po8Var, i), k57Var.f(p27Var, po8Var, i + 1));
                    return;
                }
            default:
                po8Var.Z(k57Var.f(p27Var, po8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(po8 po8Var, p27 p27Var) {
        byte b = this.a;
        int i = this.c;
        k57 k57Var = this.b;
        switch (b) {
            case 0:
                po8Var.W(k57Var.f(p27Var, po8Var, i));
                return;
            default:
                po8Var.O(k57Var.f(p27Var, po8Var, i));
                return;
        }
    }
}
