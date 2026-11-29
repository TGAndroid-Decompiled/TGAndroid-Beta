package defpackage;
public final class dvb implements Runnable {
    public final byte a;
    public final mvb b;

    public dvb(mvb mvbVar, byte b) {
        this.a = b;
        this.b = mvbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mvb mvbVar = this.b;
        switch (b) {
            case 0:
                kvb kvbVar = mvbVar.N;
                if (kvbVar != null) {
                    long j = kvbVar.a;
                    if (j > 0) {
                        mvbVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gvb gvbVar = mvbVar.a;
                if (gvbVar != null) {
                    gvbVar.S1();
                    return;
                }
                return;
            default:
                gvb gvbVar2 = mvbVar.a;
                if (gvbVar2 != null) {
                    gvbVar2.V();
                    return;
                }
                return;
        }
    }
}
