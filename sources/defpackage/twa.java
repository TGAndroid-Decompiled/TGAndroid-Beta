package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class twa implements RequestDelegate {
    public final byte a;
    public final sya b;

    public twa(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sya syaVar = this.b;
        switch (b) {
            case 0:
                syaVar.getClass();
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        sya syaVar2 = syaVar;
                        switch (b2) {
                            case 0:
                                dva dvaVar = syaVar2.s3;
                                syaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ef7.s1(syaVar2.a).j4(paymentForm.users, false);
                                    syaVar2.q3 = paymentForm;
                                    hl.r(dvaVar);
                                    hl.d3(dvaVar);
                                    return;
                                }
                                w21 Z = syaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                syaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ef7.s1(syaVar2.a).j4(paymentForm2.users, false);
                                    syaVar2.q3 = paymentForm2;
                                    syaVar2.f2();
                                    return;
                                }
                                w21 Z2 = syaVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        sya syaVar2 = syaVar;
                        switch (b2) {
                            case 0:
                                dva dvaVar = syaVar2.s3;
                                syaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ef7.s1(syaVar2.a).j4(paymentForm.users, false);
                                    syaVar2.q3 = paymentForm;
                                    hl.r(dvaVar);
                                    hl.d3(dvaVar);
                                    return;
                                }
                                w21 Z = syaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                syaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ef7.s1(syaVar2.a).j4(paymentForm2.users, false);
                                    syaVar2.q3 = paymentForm2;
                                    syaVar2.f2();
                                    return;
                                }
                                w21 Z2 = syaVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
        }
    }
}
