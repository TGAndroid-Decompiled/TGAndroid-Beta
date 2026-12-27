package defpackage;
public final class qbe implements ve {
    public final byte a;
    public final ybe b;

    public qbe(ybe ybeVar, byte b) {
        this.a = b;
        this.b = ybeVar;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        ybe ybeVar = this.b;
        switch (b) {
            case 0:
                ybeVar.finishFragment();
                return;
            case 1:
                ybeVar.J0();
                ybeVar.finishFragment();
                return;
            case 2:
                ybeVar.U = "";
                ybeVar.M0(false);
                return;
            case 3:
                ybeVar.q0();
                return;
            default:
                ybeVar.w0();
                return;
        }
    }
}
