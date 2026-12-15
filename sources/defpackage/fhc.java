package defpackage;
public final class fhc implements vd {
    public final byte a;
    public final mhc b;

    public fhc(mhc mhcVar, byte b) {
        this.a = b;
        this.b = mhcVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        mhc mhcVar = this.b;
        switch (b) {
            case 0:
                mhcVar.finishFragment();
                return;
            case 1:
                mhcVar.C0();
                mhcVar.finishFragment();
                return;
            case 2:
                mhcVar.R = "";
                mhcVar.F0(false);
                return;
            case 3:
                mhcVar.j0();
                return;
            default:
                mhcVar.p0();
                return;
        }
    }
}
