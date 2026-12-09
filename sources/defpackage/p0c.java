package defpackage;
public final class p0c implements Runnable {
    public final byte a;
    public final y0c b;

    public p0c(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                w0c w0cVar = y0cVar.N;
                if (w0cVar != null) {
                    long j = w0cVar.a;
                    if (j > 0) {
                        y0cVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                s0c s0cVar = y0cVar.a;
                if (s0cVar != null) {
                    s0cVar.T1();
                    return;
                }
                return;
            default:
                s0c s0cVar2 = y0cVar.a;
                if (s0cVar2 != null) {
                    s0cVar2.U();
                    return;
                }
                return;
        }
    }
}
