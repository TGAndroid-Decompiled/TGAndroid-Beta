package defpackage;
public final class kx3 implements gx3 {
    public long a;
    public long b;
    public final String c;
    public final lx3 d;

    public kx3(lx3 lx3Var, String str) {
        this.d = lx3Var;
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
