package defpackage;

import org.telegram.tgnet.TLRPC;
public final class a0b implements Runnable {
    public final byte a;
    public final e1b b;
    public final TLRPC.TL_payments_paymentResult c;

    public a0b(e1b e1bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = e1bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        e1b e1bVar = this.b;
        switch (b) {
            case 0:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ef7.s1(e1bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
