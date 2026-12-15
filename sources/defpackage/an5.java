package defpackage;

import java.util.List;
public final class an5 extends ai0 {
    public final List d;
    public final long e;

    public an5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((nn5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long d() {
        b();
        nn5 nn5Var = (nn5) this.d.get((int) this.c);
        return this.e + nn5Var.e + nn5Var.c;
    }
}
