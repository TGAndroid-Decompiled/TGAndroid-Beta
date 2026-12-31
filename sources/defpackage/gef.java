package defpackage;
public final class gef implements te {
    public final byte a;
    public final nef b;

    public gef(nef nefVar, byte b) {
        this.a = b;
        this.b = nefVar;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        nef nefVar = this.b;
        switch (b) {
            case 0:
                nefVar.J0();
                nefVar.finishFragment();
                return;
            case 1:
                nefVar.U = "";
                nefVar.M0(false);
                return;
            case 2:
                nefVar.p0();
                return;
            case 3:
                nefVar.v0();
                return;
            default:
                nefVar.finishFragment();
                return;
        }
    }
}
