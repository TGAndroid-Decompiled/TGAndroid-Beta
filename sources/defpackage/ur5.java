package defpackage;

import java.util.List;
public final class ur5 extends mi0 {
    public final List d;
    public final long e;

    public ur5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long B() {
        a();
        return this.e + ((hs5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long n0() {
        a();
        hs5 hs5Var = (hs5) this.d.get((int) this.c);
        return this.e + hs5Var.e + hs5Var.c;
    }
}
