package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l4b implements Runnable {
    public final byte a;
    public final o5b b;
    public final TLRPC.TL_payments_paymentResult c;

    public l4b(o5b o5bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = o5bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        o5b o5bVar = this.b;
        switch (b) {
            case 0:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                li7.s1(o5bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
