package defpackage;
public final class dw3 implements zv3 {
    public long a;
    public long b;
    public final String c;
    public final ew3 d;

    public dw3(ew3 ew3Var, String str) {
        this.d = ew3Var;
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
