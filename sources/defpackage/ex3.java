package defpackage;
public final class ex3 implements ax3 {
    public long a;
    public long b;
    public final String c;
    public final fx3 d;

    public ex3(fx3 fx3Var, String str) {
        this.d = fx3Var;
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
    public final void F(boolean z) {
    }

    @Override
    public final void S(String str) {
    }

    @Override
    public final void n(long j, long j2) {
    }
}
