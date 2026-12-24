package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ufb implements Runnable {
    public final byte a;
    public final ygb b;
    public final TLRPC.TL_payments_paymentResult c;

    public ufb(ygb ygbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = ygbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        ygb ygbVar = this.b;
        switch (b) {
            case 0:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                return;
            default:
                pq7.v1(ygbVar.a).d4(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
