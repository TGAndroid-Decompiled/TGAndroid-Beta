package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tb implements RequestDelegate {
    public final byte a;
    public final fc b;
    public final de c;

    public tb(fc fcVar, de deVar, byte b) {
        this.a = b;
        this.b = fcVar;
        this.c = deVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fc fcVar = this.b;
                fcVar.getClass();
                final de deVar = this.c;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        de deVar2 = deVar;
                        fc fcVar2 = fcVar;
                        switch (b) {
                            case 0:
                                fcVar2.G0(deVar2, tLObject2, tL_error2);
                                return;
                            default:
                                fcVar2.J0(deVar2, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                final fc fcVar2 = this.b;
                final de deVar2 = this.c;
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        de deVar22 = deVar2;
                        fc fcVar22 = fcVar2;
                        switch (b) {
                            case 0:
                                fcVar22.G0(deVar22, tLObject2, tL_error2);
                                return;
                            default:
                                fcVar22.J0(deVar22, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
