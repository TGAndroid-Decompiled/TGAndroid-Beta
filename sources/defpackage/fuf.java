package defpackage;
public final class fuf implements ubf {
    public final byte a;
    public final luf b;

    public fuf(luf lufVar, byte b) {
        this.a = b;
        this.b = lufVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        luf lufVar = this.b;
        switch (b) {
            case 0:
                lufVar.p0((ubf) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    v41.b0(lufVar).f0(str, false);
                    return;
                }
                o41 I = v41.b0(lufVar).I(2131623990, fj6.M0(2131742597, null), fj6.M0(2131742595, null));
                I.j = 5000;
                I.j();
                lufVar.a.j3.O(true);
                return;
            default:
                lufVar.m0((Boolean) obj);
                return;
        }
    }
}
