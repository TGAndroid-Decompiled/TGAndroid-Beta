package defpackage;
public final class pb implements ubf {
    public final byte a;
    public final dc b;

    public pb(dc dcVar, byte b) {
        this.a = b;
        this.b = dcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dc dcVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new pg2(dcVar, (l2d) obj, (byte) 22));
                return;
            case 1:
                dcVar.e0.commission_permille = ((Integer) obj).intValue();
                dcVar.T0();
                return;
            default:
                dcVar.e0.duration_months = ((Integer) dcVar.g0.get(((Integer) obj).intValue())).intValue();
                dcVar.T0();
                return;
        }
    }
}
