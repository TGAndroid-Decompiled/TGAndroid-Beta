package defpackage;
public final class nyc implements vhc {
    public final byte a;
    public final syc b;

    public nyc(syc sycVar, byte b) {
        this.a = b;
        this.b = sycVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        syc sycVar = this.b;
        switch (b) {
            case 0:
                sycVar.h0((vhc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    p31.b0(sycVar).f0(str, false);
                    return;
                }
                h31 I = p31.b0(sycVar).I(2131623990, ue6.M0(2131742826, null), ue6.M0(2131742824, null));
                I.j = 5000;
                I.j();
                sycVar.a.g3.O(true);
                return;
            default:
                sycVar.e0((Boolean) obj);
                return;
        }
    }
}
