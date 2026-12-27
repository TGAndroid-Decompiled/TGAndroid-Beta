package defpackage;
public final class cbb implements ve {
    public final byte a;
    public final geb b;

    public cbb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.X1();
                return;
            case 1:
                pxe.Y0(gebVar.a, gebVar.K0, gebVar.getContext());
                return;
            default:
                gebVar.X1();
                return;
        }
    }
}
