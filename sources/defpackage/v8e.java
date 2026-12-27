package defpackage;
public final class v8e implements zb6, yb6 {
    public final l9e a;
    public final vh7 b;
    public final long c;
    public final int d;

    public v8e(l9e l9eVar, vh7 vh7Var, long j, int i) {
        this.a = l9eVar;
        this.b = vh7Var;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(String str) {
        an.h3(new r8e(this.a, str, this.b, this.c, this.d, (byte) 1));
    }

    @Override
    public final void n(Exception exc) {
        an.h3(new zk7(this.a, this.b, this.c, this.d, (byte) 20));
    }
}
