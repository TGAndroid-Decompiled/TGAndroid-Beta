package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u0b implements Runnable {
    public final byte a;
    public final d3b b;
    public final TLRPC.TL_payments_paymentResult c;

    public u0b(d3b d3bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = d3bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        d3b d3bVar = this.b;
        switch (b) {
            case 0:
                li7.s1(d3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                li7.s1(d3bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
