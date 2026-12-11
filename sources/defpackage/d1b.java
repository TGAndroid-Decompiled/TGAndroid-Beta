package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class d1b implements RequestDelegate {
    public final byte a;
    public final d3b b;

    public d1b(d3b d3bVar, byte b) {
        this.a = b;
        this.b = d3bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d3b d3bVar = this.b;
        switch (b) {
            case 0:
                d3bVar.getClass();
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        d3b d3bVar2 = d3bVar;
                        switch (b2) {
                            case 0:
                                nza nzaVar = d3bVar2.s3;
                                d3bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    li7.s1(d3bVar2.a).k4(paymentForm.users, false);
                                    d3bVar2.q3 = paymentForm;
                                    am.r(nzaVar);
                                    am.f3(nzaVar);
                                    return;
                                }
                                e41 Z = d3bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                d3bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    li7.s1(d3bVar2.a).k4(paymentForm2.users, false);
                                    d3bVar2.q3 = paymentForm2;
                                    d3bVar2.b2();
                                    return;
                                }
                                e41 Z2 = d3bVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        d3b d3bVar2 = d3bVar;
                        switch (b2) {
                            case 0:
                                nza nzaVar = d3bVar2.s3;
                                d3bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    li7.s1(d3bVar2.a).k4(paymentForm.users, false);
                                    d3bVar2.q3 = paymentForm;
                                    am.r(nzaVar);
                                    am.f3(nzaVar);
                                    return;
                                }
                                e41 Z = d3bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                d3bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    li7.s1(d3bVar2.a).k4(paymentForm2.users, false);
                                    d3bVar2.q3 = paymentForm2;
                                    d3bVar2.b2();
                                    return;
                                }
                                e41 Z2 = d3bVar2.j().Z(tL_error2);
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
