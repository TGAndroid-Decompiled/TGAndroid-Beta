package defpackage;

import java.util.List;
public final class ss5 extends jj0 {
    public final List d;
    public final long e;

    public ss5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long j0() {
        a();
        ft5 ft5Var = (ft5) this.d.get((int) this.c);
        return this.e + ft5Var.e + ft5Var.c;
    }

    @Override
    public final long y() {
        a();
        return this.e + ((ft5) this.d.get((int) this.c)).e;
    }
}
