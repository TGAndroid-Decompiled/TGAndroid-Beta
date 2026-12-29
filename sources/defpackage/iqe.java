package defpackage;
public final class iqe implements Runnable {
    public final byte a;
    public final rqe b;

    public iqe(rqe rqeVar, byte b) {
        this.a = b;
        this.b = rqeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rqe rqeVar = this.b;
        switch (b) {
            case 0:
                rqeVar.x();
                return;
            case 1:
                pqe pqeVar = rqeVar.Q;
                if (pqeVar != null) {
                    long j = pqeVar.a;
                    if (j > 0) {
                        rqeVar.L = j;
                        return;
                    }
                    return;
                }
                return;
            case 2:
                kqe kqeVar = rqeVar.a;
                if (kqeVar != null) {
                    kqeVar.g0();
                    return;
                }
                return;
            default:
                kqe kqeVar2 = rqeVar.a;
                if (kqeVar2 != null) {
                    kqeVar2.u();
                    return;
                }
                return;
        }
    }
}
