package defpackage;
public final class axb implements Runnable {
    public final byte a;
    public final kxb b;

    public axb(kxb kxbVar, byte b) {
        this.a = b;
        this.b = kxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kxb kxbVar = this.b;
        switch (b) {
            case 0:
                ixb ixbVar = kxbVar.N;
                if (ixbVar != null) {
                    long j = ixbVar.a;
                    if (j > 0) {
                        kxbVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                exb exbVar = kxbVar.a;
                if (exbVar != null) {
                    exbVar.V1();
                    return;
                }
                return;
            default:
                exb exbVar2 = kxbVar.a;
                if (exbVar2 != null) {
                    exbVar2.V();
                    return;
                }
                return;
        }
    }
}
