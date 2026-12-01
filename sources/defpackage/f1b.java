package defpackage;

import org.telegram.tgnet.TLRPC;
public final class f1b implements Runnable {
    public final byte a;
    public final j2b b;
    public final TLRPC.TL_payments_paymentResult c;

    public f1b(j2b j2bVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = j2bVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        j2b j2bVar = this.b;
        switch (b) {
            case 0:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 1:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 2:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            case 3:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
            default:
                fg7.s1(j2bVar.a).Y3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
