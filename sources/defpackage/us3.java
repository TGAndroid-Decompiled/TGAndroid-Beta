package defpackage;
public final class us3 implements qs3 {
    public long a;
    public long b;
    public final String c;
    public final vs3 d;

    public us3(vs3 vs3Var, String str) {
        this.d = vs3Var;
        this.c = str;
    }

    @Override
    public final int getObserverTag() {
        return 0;
    }

    @Override
    public final void h(long j, long j2) {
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
