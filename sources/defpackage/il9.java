package defpackage;
public final class il9 implements ov7 {
    public final sv7 a;
    public final int b;
    public final boolean c;
    public final zmc d;

    public il9(sv7 sv7Var, int i, boolean z, zmc zmcVar) {
        this.a = sv7Var;
        this.b = i;
        this.c = z;
        this.d = zmcVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, sv7.I3);
        im9 f0 = im9.f0(this.b, this.c);
        if (f0 != null) {
            this.d.a(f0);
        }
    }
}
