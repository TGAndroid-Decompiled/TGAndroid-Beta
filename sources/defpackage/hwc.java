package defpackage;
public final class hwc implements rfc {
    public final byte a;
    public final mwc b;

    public hwc(mwc mwcVar, byte b) {
        this.a = b;
        this.b = mwcVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mwc mwcVar = this.b;
        switch (b) {
            case 0:
                mwcVar.h0((rfc) obj);
                return;
            case 1:
                String str = (String) obj;
                if (str != null) {
                    d41.b0(mwcVar).f0(str, false);
                    return;
                }
                v31 I = d41.b0(mwcVar).I(2131623990, nd6.M0(2131742807, null), nd6.M0(2131742805, null));
                I.j = 5000;
                I.j();
                mwcVar.a.g3.O(true);
                return;
            default:
                mwcVar.e0((Boolean) obj);
                return;
        }
    }
}
