package defpackage;
public final class msc implements we {
    public final byte a;
    public final usc b;

    public msc(usc uscVar, byte b) {
        this.a = b;
        this.b = uscVar;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        usc uscVar = this.b;
        switch (b) {
            case 0:
                uscVar.finishFragment();
                return;
            case 1:
                uscVar.J0();
                uscVar.finishFragment();
                return;
            case 2:
                uscVar.U = "";
                uscVar.M0(false);
                return;
            case 3:
                uscVar.p0();
                return;
            default:
                uscVar.w0();
                return;
        }
    }
}
