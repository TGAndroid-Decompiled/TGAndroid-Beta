package defpackage;
public final class cfc implements td {
    public final byte a;
    public final lfc b;

    public cfc(lfc lfcVar, byte b) {
        this.a = b;
        this.b = lfcVar;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        lfc lfcVar = this.b;
        switch (b) {
            case 0:
                lfcVar.finishFragment();
                return;
            case 1:
                lfcVar.G0();
                lfcVar.finishFragment();
                return;
            case 2:
                lfcVar.S = "";
                lfcVar.J0(false);
                return;
            case 3:
                lfcVar.o0();
                return;
            default:
                lfcVar.u0();
                return;
        }
    }
}
