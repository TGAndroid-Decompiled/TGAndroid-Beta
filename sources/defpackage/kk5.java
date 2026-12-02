package defpackage;

import java.util.List;
public final class kk5 extends oh0 {
    public final List d;
    public final long e;

    public kk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((yk5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long i() {
        b();
        yk5 yk5Var = (yk5) this.d.get((int) this.c);
        return this.e + yk5Var.e + yk5Var.c;
    }
}
