package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
public final class rx2 implements Runnable {
    public final byte a;
    public final jhe b;
    public final TLObject c;
    public final TLRPC.TL_error d;

    public rx2(jhe jheVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = jheVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = null;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        jhe jheVar = this.b;
        switch (b) {
            case 0:
                jheVar.a(tLObject, tL_error);
                return;
            case 1:
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueStats) {
                    obj = ((TLRPC.TL_payments_starsRevenueStats) tLObject).status;
                }
                jheVar.a(obj, tL_error);
                return;
            case 2:
                if (tLObject instanceof TL_fragment.TL_collectibleInfo) {
                    obj = (TL_fragment.TL_collectibleInfo) tLObject;
                }
                jheVar.a(obj, tL_error);
                return;
            default:
                jheVar.a(tLObject, tL_error);
                return;
        }
    }
}
