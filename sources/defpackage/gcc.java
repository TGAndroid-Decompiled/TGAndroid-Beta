package defpackage;
public final class gcc implements ed {
    public final byte a;
    public final pcc b;

    public gcc(pcc pccVar, byte b) {
        this.a = b;
        this.b = pccVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        pcc pccVar = this.b;
        switch (b) {
            case 0:
                pccVar.finishFragment();
                return;
            case 1:
                pccVar.F0();
                pccVar.finishFragment();
                return;
            case 2:
                pccVar.S = "";
                pccVar.I0(false);
                return;
            case 3:
                pccVar.n0();
                return;
            default:
                pccVar.t0();
                return;
        }
    }
}
