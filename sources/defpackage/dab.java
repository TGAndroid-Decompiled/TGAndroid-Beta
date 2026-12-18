package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dab implements Runnable {
    public final byte a;
    public final pcb b;
    public final TLRPC.TL_payments_paymentResult c;

    public dab(pcb pcbVar, TLRPC.TL_payments_paymentResult tL_payments_paymentResult, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = tL_payments_paymentResult;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_payments_paymentResult tL_payments_paymentResult = this.c;
        pcb pcbVar = this.b;
        switch (b) {
            case 0:
                ep7.s1(pcbVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
            default:
                ep7.s1(pcbVar.a).Z3(tL_payments_paymentResult.updates, false);
                return;
        }
    }
}
