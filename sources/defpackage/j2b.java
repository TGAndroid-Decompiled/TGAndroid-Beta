package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j2b implements Runnable {
    public final byte a;
    public final v4b b;
    public final TLRPC.TL_payments_paymentResult c;

    public j2b(v4b v4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                oj7.s1(v4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                oj7.s1(v4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
