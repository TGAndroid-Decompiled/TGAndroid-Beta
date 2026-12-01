package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pxa implements Runnable {
    public final byte a;
    public final xza b;
    public final TLRPC.TL_payments_paymentResult c;

    public pxa(xza xzaVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                fg7.s1(xzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            default:
                fg7.s1(xzaVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
