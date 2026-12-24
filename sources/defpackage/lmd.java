package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class lmd implements Runnable {
    public final byte a;
    public final omd b;
    public final nmd c;

    public lmd(omd omdVar, nmd nmdVar, byte b) {
        this.a = b;
        this.b = omdVar;
        this.c = nmdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nmd nmdVar = this.c;
        omd omdVar = this.b;
        switch (b) {
            case 0:
                if (((nmd) omdVar.c) == nmdVar) {
                    omdVar.d = null;
                    omdVar.j(nmdVar);
                    return;
                }
                return;
            case 1:
                if (((nmd) omdVar.c) == nmdVar) {
                    lmd lmdVar = (lmd) omdVar.d;
                    if (lmdVar != null) {
                        cn.r(lmdVar);
                        omdVar.d = null;
                    }
                    int i = nmdVar.d;
                    if (i == 0) {
                        omdVar.j(nmdVar);
                        return;
                    }
                    lmd lmdVar2 = new lmd(omdVar, nmdVar, (byte) 2);
                    omdVar.e = lmdVar2;
                    cn.h3(lmdVar2, 20000L);
                    wq2 wq2Var = nmdVar.a;
                    ((ConnectionsManager) wq2Var.b).checkWebProxyInternal(nmdVar.b, i, new mmd(omdVar, nmdVar));
                    return;
                }
                return;
            default:
                if (((nmd) omdVar.c) == nmdVar) {
                    omdVar.e = null;
                    omdVar.j(nmdVar);
                    return;
                }
                return;
        }
    }
}
