package defpackage;
public final class ohc implements vd {
    public final byte a;
    public final vhc b;

    public ohc(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.finishFragment();
                return;
            case 1:
                vhcVar.C0();
                vhcVar.finishFragment();
                return;
            case 2:
                vhcVar.R = "";
                vhcVar.F0(false);
                return;
            case 3:
                vhcVar.j0();
                return;
            default:
                vhcVar.p0();
                return;
        }
    }
}
