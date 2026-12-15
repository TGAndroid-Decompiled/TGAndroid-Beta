package defpackage;
public final class mhc implements vd {
    public final byte a;
    public final thc b;

    public mhc(thc thcVar, byte b) {
        this.a = b;
        this.b = thcVar;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        thc thcVar = this.b;
        switch (b) {
            case 0:
                thcVar.finishFragment();
                return;
            case 1:
                thcVar.C0();
                thcVar.finishFragment();
                return;
            case 2:
                thcVar.R = "";
                thcVar.F0(false);
                return;
            case 3:
                thcVar.j0();
                return;
            default:
                thcVar.p0();
                return;
        }
    }
}
