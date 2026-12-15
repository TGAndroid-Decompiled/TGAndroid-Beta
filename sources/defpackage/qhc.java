package defpackage;
public final class qhc implements vd {
    public final byte a;
    public final xhc b;

    public qhc(xhc xhcVar, byte b) {
        this.a = b;
        this.b = xhcVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        xhc xhcVar = this.b;
        switch (b) {
            case 0:
                xhcVar.finishFragment();
                return;
            case 1:
                xhcVar.C0();
                xhcVar.finishFragment();
                return;
            case 2:
                xhcVar.R = "";
                xhcVar.F0(false);
                return;
            case 3:
                xhcVar.j0();
                return;
            default:
                xhcVar.p0();
                return;
        }
    }
}
