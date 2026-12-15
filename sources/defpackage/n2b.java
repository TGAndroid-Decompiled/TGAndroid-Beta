package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n2b implements RequestDelegate {
    public final byte a;
    public final p4b b;

    public n2b(p4b p4bVar, byte b) {
        this.a = b;
        this.b = p4bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p4b p4bVar = this.b;
        switch (b) {
            case 0:
                p4bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        p4b p4bVar2 = p4bVar;
                        switch (b2) {
                            case 0:
                                x0b x0bVar = p4bVar2.s3;
                                p4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ij7.s1(p4bVar2.a).k4(paymentForm.users, false);
                                    p4bVar2.q3 = paymentForm;
                                    bm.r(x0bVar);
                                    bm.f3(x0bVar);
                                    return;
                                }
                                e41 Z = p4bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                p4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ij7.s1(p4bVar2.a).k4(paymentForm2.users, false);
                                    p4bVar2.q3 = paymentForm2;
                                    p4bVar2.b2();
                                    return;
                                }
                                e41 Z2 = p4bVar2.j().Z(tL_error2);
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
                        p4b p4bVar2 = p4bVar;
                        switch (b2) {
                            case 0:
                                x0b x0bVar = p4bVar2.s3;
                                p4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ij7.s1(p4bVar2.a).k4(paymentForm.users, false);
                                    p4bVar2.q3 = paymentForm;
                                    bm.r(x0bVar);
                                    bm.f3(x0bVar);
                                    return;
                                }
                                e41 Z = p4bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                p4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ij7.s1(p4bVar2.a).k4(paymentForm2.users, false);
                                    p4bVar2.q3 = paymentForm2;
                                    p4bVar2.b2();
                                    return;
                                }
                                e41 Z2 = p4bVar2.j().Z(tL_error2);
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
