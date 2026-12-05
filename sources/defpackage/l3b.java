package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l3b implements Runnable {
    public final byte a;
    public final o4b b;
    public final TLRPC.TL_payments_paymentResult c;

    public l3b(o4b o4bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = o4bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        o4b o4bVar = this.b;
        switch (b) {
            case 0:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                kh7.s1(o4bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
