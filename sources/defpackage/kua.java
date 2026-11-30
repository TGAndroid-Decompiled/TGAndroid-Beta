package defpackage;
public final class kua implements ed {
    public final byte a;
    public final kxa b;

    public kua(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.Y1();
                return;
            case 1:
                otc.K0(kxaVar.a, kxaVar.J0, kxaVar.getContext());
                return;
            default:
                kxaVar.Y1();
                return;
        }
    }
}
