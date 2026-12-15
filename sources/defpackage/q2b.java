package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class q2b implements RequestDelegate {
    public final byte a;
    public final s4b b;

    public q2b(s4b s4bVar, byte b) {
        this.a = b;
        this.b = s4bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final s4b s4bVar = this.b;
        switch (b) {
            case 0:
                s4bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        s4b s4bVar2 = s4bVar;
                        switch (b2) {
                            case 0:
                                a1b a1bVar = s4bVar2.s3;
                                s4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    lj7.s1(s4bVar2.a).k4(paymentForm.users, false);
                                    s4bVar2.q3 = paymentForm;
                                    bm.r(a1bVar);
                                    bm.f3(a1bVar);
                                    return;
                                }
                                e41 Z = s4bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                s4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    lj7.s1(s4bVar2.a).k4(paymentForm2.users, false);
                                    s4bVar2.q3 = paymentForm2;
                                    s4bVar2.b2();
                                    return;
                                }
                                e41 Z2 = s4bVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        s4b s4bVar2 = s4bVar;
                        switch (b2) {
                            case 0:
                                a1b a1bVar = s4bVar2.s3;
                                s4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    lj7.s1(s4bVar2.a).k4(paymentForm.users, false);
                                    s4bVar2.q3 = paymentForm;
                                    bm.r(a1bVar);
                                    bm.f3(a1bVar);
                                    return;
                                }
                                e41 Z = s4bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                s4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    lj7.s1(s4bVar2.a).k4(paymentForm2.users, false);
                                    s4bVar2.q3 = paymentForm2;
                                    s4bVar2.b2();
                                    return;
                                }
                                e41 Z2 = s4bVar2.j().Z(tL_error2);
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
