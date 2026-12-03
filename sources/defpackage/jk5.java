package defpackage;

import java.util.List;
public final class jk5 extends oh0 {
    public final List d;
    public final long e;

    public jk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((xk5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long i() {
        b();
        xk5 xk5Var = (xk5) this.d.get((int) this.c);
        return this.e + xk5Var.e + xk5Var.c;
    }
}
