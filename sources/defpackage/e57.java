package defpackage;

import java.util.List;
public final class e57 implements q57, r57 {
    public final byte a;
    public final w57 b;
    public final int c;

    public e57(w57 w57Var, int i, byte b) {
        this.a = b;
        this.b = w57Var;
        this.c = i;
    }

    @Override
    public final void b(ip8 ip8Var, a37 a37Var, List list) {
        byte b = this.a;
        int i = this.c;
        w57 w57Var = this.b;
        switch (b) {
            case 1:
                ip8Var.Z(w57Var.f(a37Var, ip8Var, i), list);
                return;
            case 2:
                if (list.size() == 1) {
                    ip8Var.A0(w57Var.f(a37Var, ip8Var, i), (kz6) list.get(0));
                    return;
                } else {
                    ip8Var.r0(list, w57Var.f(a37Var, ip8Var, i), w57Var.f(a37Var, ip8Var, i + 1));
                    return;
                }
            default:
                ip8Var.Z(w57Var.f(a37Var, ip8Var, i), list);
                return;
        }
    }

    @Override
    public final void f(ip8 ip8Var, a37 a37Var) {
        byte b = this.a;
        int i = this.c;
        w57 w57Var = this.b;
        switch (b) {
            case 0:
                ip8Var.W(w57Var.f(a37Var, ip8Var, i));
                return;
            default:
                ip8Var.O(w57Var.f(a37Var, ip8Var, i));
                return;
        }
    }
}
