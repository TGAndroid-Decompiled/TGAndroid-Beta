package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mv2 implements Runnable {
    public final byte a;
    public final zkc b;
    public final TLObject c;
    public final TLRPC.TL_error d;

    public mv2(zkc zkcVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = zkcVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override
    public final void run() {
        TLRPC.TL_starsRevenueStatus tL_starsRevenueStatus;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        zkc zkcVar = this.b;
        switch (b) {
            case 0:
                zkcVar.a(tLObject, tL_error);
                return;
            default:
                if (tLObject instanceof TLRPC.TL_payments_starsRevenueStats) {
                    tL_starsRevenueStatus = ((TLRPC.TL_payments_starsRevenueStats) tLObject).status;
                } else {
                    tL_starsRevenueStatus = null;
                }
                zkcVar.a(tL_starsRevenueStatus, tL_error);
                return;
        }
    }
}
