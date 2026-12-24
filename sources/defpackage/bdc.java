package defpackage;
public final class bdc implements Runnable {
    public final byte a;
    public final kdc b;

    public bdc(kdc kdcVar, byte b) {
        this.a = b;
        this.b = kdcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kdc kdcVar = this.b;
        switch (b) {
            case 0:
                kdcVar.x();
                return;
            case 1:
                idc idcVar = kdcVar.Q;
                if (idcVar != null) {
                    long j = idcVar.a;
                    if (j > 0) {
                        kdcVar.L = j;
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ddc ddcVar = kdcVar.a;
                if (ddcVar != null) {
                    ddcVar.r0();
                    return;
                }
                return;
            default:
                ddc ddcVar2 = kdcVar.a;
                if (ddcVar2 != null) {
                    ddcVar2.G();
                    return;
                }
                return;
        }
    }
}
