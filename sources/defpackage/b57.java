package defpackage;

import java.util.List;
public final class b57 implements q57, r57, ew2 {
    public final w57 a;
    public final int b;
    public final int c;

    public b57(w57 w57Var, int i, int i2) {
        this.a = w57Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void accept(Object obj) {
        ip8 ip8Var = (ip8) obj;
        w57 w57Var = this.a;
        ((d47) w57Var.a.get()).getClass();
        u57 u57Var = w57Var.n;
        if (u57Var != null) {
            u57Var.setFixedSize(this.b, this.c);
        }
    }

    @Override
    public final void b(ip8 ip8Var, a37 a37Var, List list) {
        w57 w57Var = this.a;
        ip8Var.r0(list, w57Var.f(a37Var, ip8Var, this.b), w57Var.f(a37Var, ip8Var, this.c));
    }

    @Override
    public final void f(ip8 ip8Var, a37 a37Var) {
        w57 w57Var = this.a;
        ip8Var.P(w57Var.f(a37Var, ip8Var, this.b), w57Var.f(a37Var, ip8Var, this.c));
    }
}
