package defpackage;

import java.util.List;
public final class fn5 extends qi0 {
    public final List d;
    public final long e;

    public fn5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long i() {
        a();
        return this.e + ((sn5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long k() {
        a();
        sn5 sn5Var = (sn5) this.d.get((int) this.c);
        return this.e + sn5Var.e + sn5Var.c;
    }
}
