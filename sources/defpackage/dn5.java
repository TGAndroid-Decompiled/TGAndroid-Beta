package defpackage;

import java.util.List;
public final class dn5 extends qi0 {
    public final List d;
    public final long e;

    public dn5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long i() {
        a();
        return this.e + ((qn5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long k() {
        a();
        qn5 qn5Var = (qn5) this.d.get((int) this.c);
        return this.e + qn5Var.e + qn5Var.c;
    }
}
