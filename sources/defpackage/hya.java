package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hya implements Runnable {
    public final byte a;
    public final p0b b;
    public final TLRPC.TL_payments_paymentResult c;

    public hya(p0b p0bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        p0b p0bVar = this.b;
        switch (b) {
            case 0:
                yg7.s1(p0bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
            default:
                yg7.s1(p0bVar.a).X3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
