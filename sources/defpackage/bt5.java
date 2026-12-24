package defpackage;

import java.util.List;
public final class bt5 extends mj0 {
    public final List d;
    public final long e;

    public bt5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long B() {
        a();
        return this.e + ((ot5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long u0() {
        a();
        ot5 ot5Var = (ot5) this.d.get((int) this.c);
        return this.e + ot5Var.e + ot5Var.c;
    }
}
