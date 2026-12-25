package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class cy2 implements Runnable {
    public final byte a;
    public final vwc b;
    public final TLObject c;
    public final TLRPC.TL_error d;

    public cy2(vwc vwcVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = vwcVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = null;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                vwcVar.a(tLObject, tL_error);
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueStats) {
                    obj = ((TLRPC.TL_payments_starsRevenueStats) tLObject).status;
                }
                vwcVar.a(obj, tL_error);
                return;
            case 2:
                if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
                    obj = (TL_fragment.TL_collectibleInfo) tLObject;
                }
                vwcVar.a(obj, tL_error);
                return;
            default:
                vwcVar.a(tLObject, tL_error);
                return;
        }
    }
}
