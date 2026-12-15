package defpackage;
public final class hl9 implements nv7 {
    public final rv7 a;
    public final int b;
    public final boolean c;
    public final xmc d;

    public hl9(rv7 rv7Var, int i, boolean z, xmc xmcVar) {
        this.a = rv7Var;
        this.b = i;
        this.c = z;
        this.d = xmcVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, rv7.I3);
        hm9 f0 = hm9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
