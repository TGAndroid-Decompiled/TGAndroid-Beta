package defpackage;
public final class bsf implements d8f {
    public final dsf a;
    public final boolean b;
    public final long c;

    public bsf(dsf dsfVar, boolean z, long j) {
        this.a = dsfVar;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void a(Object obj) {
        this.a.s0(this.c, (String) obj, this.b);
    }
}
