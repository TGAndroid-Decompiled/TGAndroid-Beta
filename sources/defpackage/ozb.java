package defpackage;
public final class ozb implements Runnable {
    public final byte a;
    public final xzb b;

    public ozb(xzb xzbVar, byte b) {
        this.a = b;
        this.b = xzbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xzb xzbVar = this.b;
        switch (b) {
            case 0:
                vzb vzbVar = xzbVar.N;
                if (vzbVar != null) {
                    long j = vzbVar.a;
                    if (j > 0) {
                        xzbVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                rzb rzbVar = xzbVar.a;
                if (rzbVar != null) {
                    rzbVar.T1();
                    return;
                }
                return;
            default:
                rzb rzbVar2 = xzbVar.a;
                if (rzbVar2 != null) {
                    rzbVar2.V();
                    return;
                }
                return;
        }
    }
}
