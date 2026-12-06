package defpackage;

import org.telegram.tgnet.TLRPC;
public final class u3b implements Runnable {
    public final byte a;
    public final x4b b;
    public final TLRPC.TL_payments_paymentResult c;

    public u3b(x4b x4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = x4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        x4b x4bVar = this.b;
        switch (b) {
            case 0:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                qh7.s1(x4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
