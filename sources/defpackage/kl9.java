package defpackage;
public final class kl9 implements qv7 {
    public final uv7 a;
    public final int b;
    public final boolean c;
    public final cnc d;

    public kl9(uv7 uv7Var, int i, boolean z, cnc cncVar) {
        this.a = uv7Var;
        this.b = i;
        this.c = z;
        this.d = cncVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, uv7.I3);
        km9 f0 = km9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
