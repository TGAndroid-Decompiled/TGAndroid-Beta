package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rbe implements RequestDelegate {
    public final byte a;
    public final ybe b;

    public rbe(ybe ybeVar, byte b) {
        this.a = b;
        this.b = ybeVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ybe ybeVar = this.b;
        switch (b) {
            case 0:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ybe ybeVar2 = ybeVar;
                        switch (b2) {
                            case 0:
                                ybeVar2.r0(tLObject2, tL_error2);
                                return;
                            default:
                                ybeVar2.s0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                an.h3(new tbe(ybeVar, tL_error, (byte) 1));
                return;
            case 2:
                an.h3(new tbe(ybeVar, tL_error, (byte) 0));
                return;
            case 3:
                an.h3(new tbe(ybeVar, tL_error, (byte) 3));
                return;
            default:
                ybeVar.getClass();
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ybe ybeVar2 = ybeVar;
                        switch (b2) {
                            case 0:
                                ybeVar2.r0(tLObject2, tL_error2);
                                return;
                            default:
                                ybeVar2.s0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
