package defpackage;
public final class hs9 implements r18 {
    public final v18 a;
    public final int b;
    public final boolean c;
    public final yvc d;

    public hs9(v18 v18Var, int i, boolean z, yvc yvcVar) {
        this.a = v18Var;
        this.b = i;
        this.c = z;
        this.d = yvcVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, v18.I3);
        it9 l0 = it9.l0(this.b, this.c);
        if (l0 != null) {
            this.d.a(l0);
        }
    }
}
