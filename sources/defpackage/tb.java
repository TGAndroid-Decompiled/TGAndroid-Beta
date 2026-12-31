package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class tb implements RequestDelegate {
    public final byte a;
    public final fc b;
    public final bf c;

    public tb(fc fcVar, bf bfVar, byte b) {
        this.a = b;
        this.b = fcVar;
        this.c = bfVar;
    }

    @Override
    public final void run(final TLObject tLObject, final jxb jxbVar) {
        switch (this.a) {
            case 0:
                final fc fcVar = this.b;
                fcVar.getClass();
                final bf bfVar = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        jxb jxbVar2 = jxbVar;
                        TLObject tLObject2 = tLObject;
                        bf bfVar2 = bfVar;
                        fc fcVar2 = fcVar;
                        switch (b) {
                            case 0:
                                fcVar2.N0(bfVar2, tLObject2, jxbVar2);
                                return;
                            default:
                                fcVar2.Q0(bfVar2, tLObject2, jxbVar2);
                                return;
                        }
                    }
                });
                return;
            default:
                final fc fcVar2 = this.b;
                final bf bfVar2 = this.c;
                pm.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        jxb jxbVar2 = jxbVar;
                        TLObject tLObject2 = tLObject;
                        bf bfVar22 = bfVar2;
                        fc fcVar22 = fcVar2;
                        switch (b) {
                            case 0:
                                fcVar22.N0(bfVar22, tLObject2, jxbVar2);
                                return;
                            default:
                                fcVar22.Q0(bfVar22, tLObject2, jxbVar2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
