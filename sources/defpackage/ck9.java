package defpackage;
public final class ck9 implements nu7 {
    public final ru7 a;
    public final int b;
    public final boolean c;
    public final xkc d;

    public ck9(ru7 ru7Var, int i, boolean z, xkc xkcVar) {
        this.a = ru7Var;
        this.b = i;
        this.c = z;
        this.d = xkcVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, ru7.I3);
        bl9 f0 = bl9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
