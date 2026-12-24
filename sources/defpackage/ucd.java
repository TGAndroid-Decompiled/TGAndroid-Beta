package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class ucd implements Runnable {
    public final byte a;
    public final xcd b;
    public final wcd c;

    public ucd(xcd xcdVar, wcd wcdVar, byte b) {
        this.a = b;
        this.b = xcdVar;
        this.c = wcdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wcd wcdVar = this.c;
        xcd xcdVar = this.b;
        switch (b) {
            case 0:
                if (((wcd) xcdVar.b) == wcdVar) {
                    xcdVar.c = null;
                    xcdVar.f(wcdVar);
                    return;
                }
                return;
            case 1:
                if (((wcd) xcdVar.b) == wcdVar) {
                    ucd ucdVar = (ucd) xcdVar.c;
                    if (ucdVar != null) {
                        bm.r(ucdVar);
                        xcdVar.c = null;
                    }
                    int i = wcdVar.d;
                    if (i == 0) {
                        xcdVar.f(wcdVar);
                        return;
                    }
                    ucd ucdVar2 = new ucd(xcdVar, wcdVar, (byte) 2);
                    xcdVar.d = ucdVar2;
                    bm.h3(ucdVar2, 20000L);
                    uv2 uv2Var = wcdVar.a;
                    ((ConnectionsManager) uv2Var.b).checkWebProxyInternal(wcdVar.b, i, new vcd(xcdVar, wcdVar));
                    return;
                }
                return;
            default:
                if (((wcd) xcdVar.b) == wcdVar) {
                    xcdVar.d = null;
                    xcdVar.f(wcdVar);
                    return;
                }
                return;
        }
    }
}
