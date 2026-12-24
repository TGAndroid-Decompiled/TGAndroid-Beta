package defpackage;
public final class en9 implements tw7 {
    public final xw7 a;
    public final int b;
    public final boolean c;
    public final cqc d;

    public en9(xw7 xw7Var, int i, boolean z, cqc cqcVar) {
        this.a = xw7Var;
        this.b = i;
        this.c = z;
        this.d = cqcVar;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        this.a.n(this, xw7.L3);
        ho9 e0 = ho9.e0(this.b, this.c);
        if (e0 != null) {
            this.d.a(e0);
        }
    }
}
