package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dcb implements RequestDelegate {
    public final byte a;
    public final geb b;

    public dcb(geb gebVar, byte b) {
        this.a = b;
        this.b = gebVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final geb gebVar = this.b;
        switch (b) {
            case 0:
                gebVar.getClass();
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        geb gebVar2 = gebVar;
                        switch (b2) {
                            case 0:
                                gebVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    kq7.w1(gebVar2.a).q4(paymentForm.users, false);
                                    gebVar2.w3 = paymentForm;
                                    gebVar2.e2();
                                    return;
                                }
                                q51 Z = gebVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                mab mabVar = gebVar2.y3;
                                gebVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    kq7.w1(gebVar2.a).q4(paymentForm2.users, false);
                                    gebVar2.w3 = paymentForm2;
                                    an.r(mabVar);
                                    an.h3(mabVar);
                                    return;
                                }
                                q51 Z2 = gebVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        geb gebVar2 = gebVar;
                        switch (b2) {
                            case 0:
                                gebVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    kq7.w1(gebVar2.a).q4(paymentForm.users, false);
                                    gebVar2.w3 = paymentForm;
                                    gebVar2.e2();
                                    return;
                                }
                                q51 Z = gebVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                mab mabVar = gebVar2.y3;
                                gebVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    kq7.w1(gebVar2.a).q4(paymentForm2.users, false);
                                    gebVar2.w3 = paymentForm2;
                                    an.r(mabVar);
                                    an.h3(mabVar);
                                    return;
                                }
                                q51 Z2 = gebVar2.j().Z(tL_error2);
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
