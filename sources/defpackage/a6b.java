package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a6b implements Runnable {
    public final byte a;
    public final d7b b;
    public final TLRPC.TL_payments_paymentResult c;

    public a6b(d7b d7bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = d7bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        d7b d7bVar = this.b;
        switch (b) {
            case 0:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                lj7.s1(d7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
