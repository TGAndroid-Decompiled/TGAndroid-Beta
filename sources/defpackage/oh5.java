package defpackage;

import java.util.List;
public final class oh5 extends qg0 {
    public final List d;
    public final long e;

    public oh5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((ci5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long g() {
        b();
        ci5 ci5Var = (ci5) this.d.get((int) this.c);
        return this.e + ci5Var.e + ci5Var.c;
    }
}
