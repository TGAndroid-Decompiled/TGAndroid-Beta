package defpackage;
public final class dxb implements Runnable {
    public final byte a;
    public final nxb b;

    public dxb(nxb nxbVar, byte b) {
        this.a = b;
        this.b = nxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nxb nxbVar = this.b;
        switch (b) {
            case 0:
                lxb lxbVar = nxbVar.N;
                if (lxbVar != null) {
                    long j = lxbVar.a;
                    if (j > 0) {
                        nxbVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                gxb gxbVar = nxbVar.a;
                if (gxbVar != null) {
                    gxbVar.V1();
                    return;
                }
                return;
            default:
                gxb gxbVar2 = nxbVar.a;
                if (gxbVar2 != null) {
                    gxbVar2.V();
                    return;
                }
                return;
        }
    }
}
