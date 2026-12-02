package defpackage;
public final class gdc implements md {
    public final byte a;
    public final pdc b;

    public gdc(pdc pdcVar, byte b) {
        this.a = b;
        this.b = pdcVar;
    }

    @Override
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        pdc pdcVar = this.b;
        switch (b) {
            case 0:
                pdcVar.finishFragment();
                return;
            case 1:
                pdcVar.G0();
                pdcVar.finishFragment();
                return;
            case 2:
                pdcVar.S = "";
                pdcVar.J0(false);
                return;
            case 3:
                pdcVar.o0();
                return;
            default:
                pdcVar.u0();
                return;
        }
    }
}
