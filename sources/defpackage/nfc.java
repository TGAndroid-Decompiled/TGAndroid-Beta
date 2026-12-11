package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nfc implements RequestDelegate {
    public final byte a;
    public final tfc b;

    public nfc(tfc tfcVar, byte b) {
        this.a = b;
        this.b = tfcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tfc tfcVar = this.b;
        switch (b) {
            case 0:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tfc tfcVar2 = tfcVar;
                        switch (b2) {
                            case 0:
                                tfcVar2.k0(tLObject2, tL_error2);
                                return;
                            default:
                                tfcVar2.l0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                am.f3(new pfc(tfcVar, tL_error, (byte) 1));
                return;
            case 2:
                am.f3(new pfc(tfcVar, tL_error, (byte) 0));
                return;
            case 3:
                am.f3(new pfc(tfcVar, tL_error, (byte) 3));
                return;
            default:
                tfcVar.getClass();
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tfc tfcVar2 = tfcVar;
                        switch (b2) {
                            case 0:
                                tfcVar2.k0(tLObject2, tL_error2);
                                return;
                            default:
                                tfcVar2.l0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
