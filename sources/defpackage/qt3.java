package defpackage;
public final class qt3 implements mt3 {
    public long a;
    public long b;
    public final String c;
    public final rt3 d;

    public qt3(rt3 rt3Var, String str) {
        this.d = rt3Var;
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
    public final void N(String str) {
    }

    @Override
    public final void m(long j, long j2) {
    }
}
