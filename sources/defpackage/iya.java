package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iya implements Runnable {
    public final byte a;
    public final q0b b;
    public final TLRPC.TL_payments_paymentResult c;

    public iya(q0b q0bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        q0b q0bVar = this.b;
        switch (b) {
            case 0:
                zg7.s1(q0bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            default:
                zg7.s1(q0bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
