package defpackage;

import java.util.List;
public final class b57 implements n57, o57 {
    public final byte a;
    public final t57 b;
    public final int c;

    public b57(t57 t57Var, int i, byte b) {
        this.a = b;
        this.b = t57Var;
        this.c = i;
    }

    @Override
    public final void b(fp8 fp8Var, x27 x27Var, List list) {
        byte b = this.a;
        int i = this.c;
        t57 t57Var = this.b;
        switch (b) {
            case 1:
                fp8Var.Z(t57Var.f(x27Var, fp8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    fp8Var.A0(t57Var.f(x27Var, fp8Var, i), (hz6) list.get(0));
                    return;
                } else {
                    fp8Var.r0(list, t57Var.f(x27Var, fp8Var, i), t57Var.f(x27Var, fp8Var, i + 1));
                    return;
                }
            default:
                fp8Var.Z(t57Var.f(x27Var, fp8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(fp8 fp8Var, x27 x27Var) {
        byte b = this.a;
        int i = this.c;
        t57 t57Var = this.b;
        switch (b) {
            case 0:
                fp8Var.W(t57Var.f(x27Var, fp8Var, i));
                return;
            default:
                fp8Var.O(t57Var.f(x27Var, fp8Var, i));
                return;
        }
    }
}
