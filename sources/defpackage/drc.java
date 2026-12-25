package defpackage;
public final class drc implements we {
    public final byte a;
    public final lrc b;

    public drc(lrc lrcVar, byte b) {
        this.a = b;
        this.b = lrcVar;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        lrc lrcVar = this.b;
        switch (b) {
            case 0:
                lrcVar.finishFragment();
                return;
            case 1:
                lrcVar.J0();
                lrcVar.finishFragment();
                return;
            case 2:
                lrcVar.U = "";
                lrcVar.M0(false);
                return;
            case 3:
                lrcVar.p0();
                return;
            default:
                lrcVar.w0();
                return;
        }
    }
}
