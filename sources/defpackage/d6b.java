package defpackage;

import org.telegram.tgnet.TLRPC;
public final class d6b implements Runnable {
    public final byte a;
    public final g7b b;
    public final TLRPC.TL_payments_paymentResult c;

    public d6b(g7b g7bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = g7bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        g7b g7bVar = this.b;
        switch (b) {
            case 0:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                oj7.s1(g7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
