package defpackage;
public final class ekc implements vd {
    public final byte a;
    public final lkc b;

    public ekc(lkc lkcVar, byte b) {
        this.a = b;
        this.b = lkcVar;
    }

    @Override
    public final void u(de deVar, int i) {
        byte b = this.a;
        lkc lkcVar = this.b;
        switch (b) {
            case 0:
                lkcVar.finishFragment();
                return;
            case 1:
                lkcVar.C0();
                lkcVar.finishFragment();
                return;
            case 2:
                lkcVar.R = "";
                lkcVar.F0(false);
                return;
            case 3:
                lkcVar.i0();
                return;
            default:
                lkcVar.p0();
                return;
        }
    }
}
