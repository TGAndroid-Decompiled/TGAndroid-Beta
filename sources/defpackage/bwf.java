package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class bwf implements Runnable {
    public final byte a;
    public final ewf b;
    public final dwf c;

    public bwf(ewf ewfVar, dwf dwfVar, byte b) {
        this.a = b;
        this.b = ewfVar;
        this.c = dwfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dwf dwfVar = this.c;
        ewf ewfVar = this.b;
        switch (b) {
            case 0:
                if (((dwf) ewfVar.c) == dwfVar) {
                    ewfVar.d = null;
                    ewfVar.l(dwfVar);
                    return;
                }
                return;
            case 1:
                if (((dwf) ewfVar.c) == dwfVar) {
                    bwf bwfVar = (bwf) ewfVar.d;
                    if (bwfVar != null) {
                        nm.r(bwfVar);
                        ewfVar.d = null;
                    }
                    int i = dwfVar.d;
                    if (i == 0) {
                        ewfVar.l(dwfVar);
                        return;
                    }
                    bwf bwfVar2 = new bwf(ewfVar, dwfVar, (byte) 2);
                    ewfVar.e = bwfVar2;
                    nm.i3(bwfVar2, 20000L);
                    zn2 zn2Var = dwfVar.a;
                    ((ConnectionsManager) zn2Var.b).checkWebProxyInternal(dwfVar.b, i, new cwf(ewfVar, dwfVar));
                    return;
                }
                return;
            default:
                if (((dwf) ewfVar.c) == dwfVar) {
                    ewfVar.e = null;
                    ewfVar.l(dwfVar);
                    return;
                }
                return;
        }
    }
}
