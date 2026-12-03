package defpackage;
public final class fdc implements md {
    public final byte a;
    public final odc b;

    public fdc(odc odcVar, byte b) {
        this.a = b;
        this.b = odcVar;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        odc odcVar = this.b;
        switch (b) {
            case 0:
                odcVar.finishFragment();
                return;
            case 1:
                odcVar.G0();
                odcVar.finishFragment();
                return;
            case 2:
                odcVar.S = "";
                odcVar.J0(false);
                return;
            case 3:
                odcVar.o0();
                return;
            default:
                odcVar.u0();
                return;
        }
    }
}
