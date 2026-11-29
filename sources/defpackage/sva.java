package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class sva implements RequestDelegate {
    public final byte a;
    public final sxa b;

    public sva(sxa sxaVar, byte b) {
        this.a = b;
        this.b = sxaVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final sxa sxaVar = this.b;
        switch (b) {
            case 0:
                sxaVar.getClass();
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        sxa sxaVar2 = sxaVar;
                        switch (b2) {
                            case 0:
                                eua euaVar = sxaVar2.s3;
                                sxaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ye7.t1(sxaVar2.a).k4(paymentForm.users, false);
                                    sxaVar2.q3 = paymentForm;
                                    hm.r(euaVar);
                                    hm.c3(euaVar);
                                    return;
                                }
                                v31 Z = sxaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                sxaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ye7.t1(sxaVar2.a).k4(paymentForm2.users, false);
                                    sxaVar2.q3 = paymentForm2;
                                    sxaVar2.f2();
                                    return;
                                }
                                v31 Z2 = sxaVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        sxa sxaVar2 = sxaVar;
                        switch (b2) {
                            case 0:
                                eua euaVar = sxaVar2.s3;
                                sxaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ye7.t1(sxaVar2.a).k4(paymentForm.users, false);
                                    sxaVar2.q3 = paymentForm;
                                    hm.r(euaVar);
                                    hm.c3(euaVar);
                                    return;
                                }
                                v31 Z = sxaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                sxaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ye7.t1(sxaVar2.a).k4(paymentForm2.users, false);
                                    sxaVar2.q3 = paymentForm2;
                                    sxaVar2.f2();
                                    return;
                                }
                                v31 Z2 = sxaVar2.j().Z(tL_error2);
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
