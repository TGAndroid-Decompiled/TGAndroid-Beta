package defpackage;

import java.util.List;
public final class dm5 extends zh0 {
    public final List d;
    public final long e;

    public dm5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((qm5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long i() {
        b();
        qm5 qm5Var = (qm5) this.d.get((int) this.c);
        return this.e + qm5Var.e + qm5Var.c;
    }
}
