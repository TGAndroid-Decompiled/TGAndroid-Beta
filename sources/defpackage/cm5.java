package defpackage;

import java.util.List;
public final class cm5 extends ai0 {
    public final List d;
    public final long e;

    public cm5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((pm5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long c() {
        b();
        pm5 pm5Var = (pm5) this.d.get((int) this.c);
        return this.e + pm5Var.e + pm5Var.c;
    }
}
