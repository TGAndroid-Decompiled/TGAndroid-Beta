package defpackage;

import java.util.List;
public final class lk5 extends ph0 {
    public final List d;
    public final long e;

    public lk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((zk5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long i() {
        b();
        zk5 zk5Var = (zk5) this.d.get((int) this.c);
        return this.e + zk5Var.e + zk5Var.c;
    }
}
