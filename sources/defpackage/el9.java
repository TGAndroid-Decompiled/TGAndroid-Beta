package defpackage;
public final class el9 implements kv7 {
    public final ov7 a;
    public final int b;
    public final boolean c;
    public final qmc d;

    public el9(ov7 ov7Var, int i, boolean z, qmc qmcVar) {
        this.a = ov7Var;
        this.b = i;
        this.c = z;
        this.d = qmcVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, ov7.I3);
        em9 f0 = em9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
