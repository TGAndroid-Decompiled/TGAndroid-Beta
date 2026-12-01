package defpackage;
public final class vr3 implements rr3 {
    public long a;
    public long b;
    public final String c;
    public final wr3 d;

    public vr3(wr3 wr3Var, String str) {
        this.d = wr3Var;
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
    public final void B(boolean z) {
    }

    @Override
    public final void N(String str) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
