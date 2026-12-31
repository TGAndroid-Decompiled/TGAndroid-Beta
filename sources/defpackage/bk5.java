package defpackage;

import java.util.List;
public final class bk5 extends ki0 {
    public final List d;
    public final long e;

    public bk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long f() {
        a();
        return this.e + ((ok5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long z() {
        a();
        ok5 ok5Var = (ok5) this.d.get((int) this.c);
        return this.e + ok5Var.e + ok5Var.c;
    }
}
