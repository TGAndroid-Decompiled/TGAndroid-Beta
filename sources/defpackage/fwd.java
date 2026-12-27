package defpackage;
public final class fwd implements Runnable {
    public final byte a;
    public final owd b;

    public fwd(owd owdVar, byte b) {
        this.a = b;
        this.b = owdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        owd owdVar = this.b;
        switch (b) {
            case 0:
                owdVar.x();
                return;
            case 1:
                mwd mwdVar = owdVar.Q;
                if (mwdVar != null) {
                    long j = mwdVar.a;
                    if (j > 0) {
                        owdVar.L = j;
                        return;
                    }
                    return;
                }
                return;
            case 2:
                hwd hwdVar = owdVar.a;
                if (hwdVar != null) {
                    hwdVar.T1();
                    return;
                }
                return;
            default:
                hwd hwdVar2 = owdVar.a;
                if (hwdVar2 != null) {
                    hwdVar2.S();
                    return;
                }
                return;
        }
    }
}
