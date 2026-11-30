package defpackage;
public final class ebc implements fd {
    public final byte a;
    public final nbc b;

    public ebc(nbc nbcVar, byte b) {
        this.a = b;
        this.b = nbcVar;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        nbc nbcVar = this.b;
        switch (b) {
            case 0:
                nbcVar.finishFragment();
                return;
            case 1:
                nbcVar.F0();
                nbcVar.finishFragment();
                return;
            case 2:
                nbcVar.S = "";
                nbcVar.I0(false);
                return;
            case 3:
                nbcVar.n0();
                return;
            default:
                nbcVar.t0();
                return;
        }
    }
}
