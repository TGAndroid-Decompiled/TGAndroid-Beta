package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dbb implements Runnable {
    public final byte a;
    public final ndb b;
    public final TLRPC.TL_payments_paymentResult c;

    public dbb(ndb ndbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        ndb ndbVar = this.b;
        switch (b) {
            case 0:
                cq7.w1(ndbVar.a).e4(tL_payments_paymentResult.updates, false);
                return;
            default:
                cq7.w1(ndbVar.a).e4(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
