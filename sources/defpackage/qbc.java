package defpackage;
public final class qbc implements Runnable {
    public final byte a;
    public final acc b;

    public qbc(acc accVar, byte b) {
        this.a = b;
        this.b = accVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        acc accVar = this.b;
        switch (b) {
            case 0:
                accVar.x();
                return;
            case 1:
                ybc ybcVar = accVar.Q;
                if (ybcVar != null) {
                    long j = ybcVar.a;
                    if (j > 0) {
                        accVar.L = j;
                        return;
                    }
                    return;
                }
                return;
            case 2:
                sbc sbcVar = accVar.a;
                if (sbcVar != null) {
                    sbcVar.r0();
                    return;
                }
                return;
            default:
                sbc sbcVar2 = accVar.a;
                if (sbcVar2 != null) {
                    sbcVar2.G();
                    return;
                }
                return;
        }
    }
}
