package defpackage;

import java.util.List;
public final class tk5 extends ph0 {
    public final List d;
    public final long e;

    public tk5(long j, List list) {
        super(0L, list.size() - 1);
        this.e = j;
        this.d = list;
    }

    @Override
    public final long a() {
        b();
        return this.e + ((gl5) this.d.get((int) this.c)).e;
    }

    @Override
    public final long i() {
        b();
        gl5 gl5Var = (gl5) this.d.get((int) this.c);
        return this.e + gl5Var.e + gl5Var.c;
    }
}
