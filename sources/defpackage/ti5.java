package defpackage;

import java.util.List;
public final class ti5 extends qg0 {
    public final List d;
    public final long e;

    public ti5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((gj5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long g() {
        b();
        gj5 gj5Var = (gj5) this.d.get((int) this.c);
        return this.e + gj5Var.e + gj5Var.c;
    }
}
