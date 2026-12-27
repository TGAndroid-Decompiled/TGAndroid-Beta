package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class tb implements RequestDelegate {
    public final byte a;
    public final fc b;
    public final df c;

    public tb(fc fcVar, df dfVar, byte b) {
        this.a = b;
        this.b = fcVar;
        this.c = dfVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                final fc fcVar = this.b;
                fcVar.getClass();
                final df dfVar = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        df dfVar2 = dfVar;
                        fc fcVar2 = fcVar;
                        switch (b) {
                            case 0:
                                fcVar2.N0(dfVar2, tLObject2, tL_error2);
                                return;
                            default:
                                fcVar2.Q0(dfVar2, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            default:
                final fc fcVar2 = this.b;
                final df dfVar2 = this.c;
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b = r5;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        df dfVar22 = dfVar2;
                        fc fcVar22 = fcVar2;
                        switch (b) {
                            case 0:
                                fcVar22.N0(dfVar22, tLObject2, tL_error2);
                                return;
                            default:
                                fcVar22.Q0(dfVar22, tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
