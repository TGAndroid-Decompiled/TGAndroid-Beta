package defpackage;
public final class nua implements te {
    public final byte a;
    public final zxa b;

    public nua(zxa zxaVar, byte b) {
        this.a = b;
        this.b = zxaVar;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                zxaVar.Y1();
                return;
            case 1:
                zxaVar.Y1();
                return;
            default:
                wzf.Y0(zxaVar.a, zxaVar.K0, zxaVar.getContext());
                return;
        }
    }
}
