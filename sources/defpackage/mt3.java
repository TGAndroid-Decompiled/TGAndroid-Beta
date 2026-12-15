package defpackage;
public final class mt3 implements it3 {
    public long a;
    public long b;
    public final String c;
    public final nt3 d;

    public mt3(nt3 nt3Var, String str) {
        this.d = nt3Var;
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
    public final void C(boolean z) {
    }

    @Override
    public final void O(String str) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
