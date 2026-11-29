package defpackage;

import org.telegram.tgnet.TLRPC;
public final class aza implements Runnable {
    public final byte a;
    public final e0b b;
    public final TLRPC.TL_payments_paymentResult c;

    public aza(e0b e0bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = e0bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        e0b e0bVar = this.b;
        switch (b) {
            case 0:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ye7.t1(e0bVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
