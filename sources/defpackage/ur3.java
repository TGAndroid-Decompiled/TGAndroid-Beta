package defpackage;
public final class ur3 implements qr3 {
    public long a;
    public long b;
    public final String c;
    public final vr3 d;

    public ur3(vr3 vr3Var, String str) {
        this.d = vr3Var;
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
    public final void A(boolean z) {
    }

    @Override
    public final void N(String str) {
    }

    @Override
    public final void l(long j, long j2) {
    }
}
