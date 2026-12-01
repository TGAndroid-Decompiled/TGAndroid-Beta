package defpackage;

import java.util.List;
public final class qj5 extends bh0 {
    public final List d;
    public final long e;

    public qj5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((ek5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long i() {
        b();
        ek5 ek5Var = (ek5) this.d.get((int) this.c);
        return this.e + ek5Var.e + ek5Var.c;
    }
}
