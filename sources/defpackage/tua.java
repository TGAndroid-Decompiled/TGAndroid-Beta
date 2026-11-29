package defpackage;
public final class tua implements fe {
    public final byte a;
    public final sxa b;

    public tua(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.Y1();
                return;
            case 1:
                ytc.L0(sxaVar.a, sxaVar.J0, sxaVar.getContext());
                return;
            default:
                sxaVar.Y1();
                return;
        }
    }
}
