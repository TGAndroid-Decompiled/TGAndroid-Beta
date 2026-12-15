package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rhc implements RequestDelegate {
    public final byte a;
    public final xhc b;

    public rhc(xhc xhcVar, byte b) {
        this.a = b;
        this.b = xhcVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xhc xhcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xhc xhcVar2 = xhcVar;
                        switch (b2) {
                            case 0:
                                xhcVar2.k0(tLObject2, tL_error2);
                                return;
                            default:
                                xhcVar2.l0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
            case 1:
                bm.f3(new thc(xhcVar, tL_error, (byte) 1));
                return;
            case 2:
                bm.f3(new thc(xhcVar, tL_error, (byte) 0));
                return;
            case 3:
                bm.f3(new thc(xhcVar, tL_error, (byte) 3));
                return;
            default:
                xhcVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xhc xhcVar2 = xhcVar;
                        switch (b2) {
                            case 0:
                                xhcVar2.k0(tLObject2, tL_error2);
                                return;
                            default:
                                xhcVar2.l0(tLObject2, tL_error2);
                                return;
                        }
                    }
                });
                return;
        }
    }
}
