package defpackage;

import java.util.List;
public final class ki5 extends rh0 {
    public final List d;
    public final long e;

    public ki5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((xi5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long c() {
        b();
        xi5 xi5Var = (xi5) this.d.get((int) this.c);
        return this.e + xi5Var.e + xi5Var.c;
    }
}
