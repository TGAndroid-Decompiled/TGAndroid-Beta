package defpackage;
public final class mfc implements ud {
    public final byte a;
    public final tfc b;

    public mfc(tfc tfcVar, byte b) {
        this.a = b;
        this.b = tfcVar;
    }

    @Override
    public final void p(ce ceVar, int i) {
        byte b = this.a;
        tfc tfcVar = this.b;
        switch (b) {
            case 0:
                tfcVar.finishFragment();
                return;
            case 1:
                tfcVar.C0();
                tfcVar.finishFragment();
                return;
            case 2:
                tfcVar.R = "";
                tfcVar.F0(false);
                return;
            case 3:
                tfcVar.j0();
                return;
            default:
                tfcVar.p0();
                return;
        }
    }
}
