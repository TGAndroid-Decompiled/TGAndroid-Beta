package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bcb implements Runnable {
    public final byte a;
    public final meb b;
    public final TLRPC.TL_payments_paymentResult c;

    public bcb(meb mebVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        meb mebVar = this.b;
        switch (b) {
            case 0:
                pq7.v1(mebVar.a).d4(tL_payments_paymentResult.updates, false);
                return;
            default:
                pq7.v1(mebVar.a).d4(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
