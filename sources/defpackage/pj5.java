package defpackage;

import java.util.List;
public final class pj5 extends bh0 {
    public final List d;
    public final long e;

    public pj5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((dk5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long i() {
        b();
        dk5 dk5Var = (dk5) this.d.get((int) this.c);
        return this.e + dk5Var.e + dk5Var.c;
    }
}
