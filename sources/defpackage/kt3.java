package defpackage;
public final class kt3 implements gt3 {
    public long a;
    public long b;
    public final String c;
    public final lt3 d;

    public kt3(lt3 lt3Var, String str) {
        this.d = lt3Var;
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
