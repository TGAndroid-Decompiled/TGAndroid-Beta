package defpackage;
public final class lcc implements ed {
    public final byte a;
    public final ucc b;

    public lcc(ucc uccVar, byte b) {
        this.a = b;
        this.b = uccVar;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ucc uccVar = this.b;
        switch (b) {
            case 0:
                uccVar.finishFragment();
                return;
            case 1:
                uccVar.G0();
                uccVar.finishFragment();
                return;
            case 2:
                uccVar.S = "";
                uccVar.J0(false);
                return;
            case 3:
                uccVar.o0();
                return;
            default:
                uccVar.u0();
                return;
        }
    }
}
