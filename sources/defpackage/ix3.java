package defpackage;
public final class ix3 implements ex3 {
    public long a;
    public long b;
    public final String c;
    public final jx3 d;

    public ix3(jx3 jx3Var, String str) {
        this.d = jx3Var;
        this.c = str;
    }

    @Override
    public final int getObserverTag() {
        return 0;
    }

    @Override
    public final void i(long j, long j2) {
        this.b = j;
        this.a = j2;
        this.d.b();
    }

    @Override
    public final void G(boolean z) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
