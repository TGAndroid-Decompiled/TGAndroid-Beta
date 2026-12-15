package defpackage;

import java.util.List;
public final class cn5 extends ai0 {
    public final List d;
    public final long e;

    public cn5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((pn5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long d() {
        b();
        pn5 pn5Var = (pn5) this.d.get((int) this.c);
        return this.e + pn5Var.e + pn5Var.c;
    }
}
