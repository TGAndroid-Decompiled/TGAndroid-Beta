package defpackage;
public final class du3 implements zt3 {
    public long a;
    public long b;
    public final String c;
    public final eu3 d;

    public du3(eu3 eu3Var, String str) {
        this.d = eu3Var;
        this.c = str;
    }

    @Override
    public final int getObserverTag() {
        return 0;
    }

    @Override
    public final void j(long j, long j2) {
        this.b = j;
        this.a = j2;
        this.d.b();
    }

    @Override
    public final void H(boolean z) {
    }

    @Override
    public final void T(String str) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
