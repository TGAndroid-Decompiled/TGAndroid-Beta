package defpackage;
public final class fxb implements Runnable {
    public final byte a;
    public final pxb b;

    public fxb(pxb pxbVar, byte b) {
        this.a = b;
        this.b = pxbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pxb pxbVar = this.b;
        switch (b) {
            case 0:
                nxb nxbVar = pxbVar.N;
                if (nxbVar != null) {
                    long j = nxbVar.a;
                    if (j > 0) {
                        pxbVar.I = j;
                        return;
                    }
                    return;
                }
                return;
            case 1:
                jxb jxbVar = pxbVar.a;
                if (jxbVar != null) {
                    jxbVar.V1();
                    return;
                }
                return;
            default:
                jxb jxbVar2 = pxbVar.a;
                if (jxbVar2 != null) {
                    jxbVar2.V();
                    return;
                }
                return;
        }
    }
}
