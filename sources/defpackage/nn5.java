package defpackage;

import java.util.List;
public final class nn5 extends ai0 {
    public final List d;
    public final long e;

    public nn5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((ao5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long c() {
        b();
        ao5 ao5Var = (ao5) this.d.get((int) this.c);
        return this.e + ao5Var.e + ao5Var.c;
    }
}
