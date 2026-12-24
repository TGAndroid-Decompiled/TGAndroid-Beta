package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fkc implements RequestDelegate {
    public final byte a;
    public final lkc b;

    public fkc(lkc lkcVar, byte b) {
        this.a = b;
        this.b = lkcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final lkc lkcVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lkc lkcVar2 = lkcVar;
                        switch (b2) {
                            case 0:
                                lkcVar2.j0(tLObject2, tL_error2);
                                return;
                            default:
                                lkcVar2.k0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.g3(new hkc(lkcVar, tL_error, (byte) 1));
                return;
            case 2:
                bm.g3(new hkc(lkcVar, tL_error, (byte) 0));
                return;
            case 3:
                bm.g3(new hkc(lkcVar, tL_error, (byte) 3));
                return;
            default:
                lkcVar.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        lkc lkcVar2 = lkcVar;
                        switch (b2) {
                            case 0:
                                lkcVar2.j0(tLObject2, tL_error2);
                                return;
                            default:
                                lkcVar2.k0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
