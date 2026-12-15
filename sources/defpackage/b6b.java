package defpackage;

import org.telegram.tgnet.TLRPC;
public final class b6b implements Runnable {
    public final byte a;
    public final e7b b;
    public final TLRPC.TL_payments_paymentResult c;

    public b6b(e7b e7bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = e7bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        e7b e7bVar = this.b;
        switch (b) {
            case 0:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                mj7.s1(e7bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
