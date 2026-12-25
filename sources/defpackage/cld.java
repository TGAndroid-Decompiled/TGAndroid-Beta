package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class cld implements Runnable {
    public final byte a;
    public final fld b;
    public final eld c;

    public cld(fld fldVar, eld eldVar, byte b) {
        this.a = b;
        this.b = fldVar;
        this.c = eldVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eld eldVar = this.c;
        fld fldVar = this.b;
        switch (b) {
            case 0:
                if (((eld) fldVar.c) == eldVar) {
                    fldVar.d = null;
                    fldVar.j(eldVar);
                    return;
                }
                return;
            case 1:
                if (((eld) fldVar.c) == eldVar) {
                    cld cldVar = (cld) fldVar.d;
                    if (cldVar != null) {
                        cn.r(cldVar);
                        fldVar.d = null;
                    }
                    int i = eldVar.d;
                    if (i == 0) {
                        fldVar.j(eldVar);
                        return;
                    }
                    cld cldVar2 = new cld(fldVar, eldVar, (byte) 2);
                    fldVar.e = cldVar2;
                    cn.h3(cldVar2, 20000L);
                    uq2 uq2Var = eldVar.a;
                    ((ConnectionsManager) uq2Var.b).checkWebProxyInternal(eldVar.b, i, new dld(fldVar, eldVar));
                    return;
                }
                return;
            default:
                if (((eld) fldVar.c) == eldVar) {
                    fldVar.e = null;
                    fldVar.j(eldVar);
                    return;
                }
                return;
        }
    }
}
