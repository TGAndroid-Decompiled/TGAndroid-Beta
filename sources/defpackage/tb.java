package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tb implements RequestDelegate {
    public final byte a;
    public final fc b;
    public final ee c;

    public tb(fc fcVar, ee eeVar, byte b) {
        this.a = b;
        this.b = fcVar;
        this.c = eeVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fc fcVar = this.b;
                fcVar.getClass();
                final ee eeVar = this.c;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ee eeVar2 = eeVar;
                        fc fcVar2 = fcVar;
                        switch (b) {
                            case 0:
                                fcVar2.N0(eeVar2, tLObject2, tL_error2);
                                return;
                            default:
                                fcVar2.Q0(eeVar2, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                final fc fcVar2 = this.b;
                final ee eeVar2 = this.c;
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ee eeVar22 = eeVar2;
                        fc fcVar22 = fcVar2;
                        switch (b) {
                            case 0:
                                fcVar22.N0(eeVar22, tLObject2, tL_error2);
                                return;
                            default:
                                fcVar22.Q0(eeVar22, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
