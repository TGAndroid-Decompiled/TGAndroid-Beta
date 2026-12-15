package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class t2b implements RequestDelegate {
    public final byte a;
    public final v4b b;

    public t2b(v4b v4bVar, byte b) {
        this.a = b;
        this.b = v4bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        v4b v4bVar2 = v4bVar;
                        switch (b2) {
                            case 0:
                                d1b d1bVar = v4bVar2.s3;
                                v4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    oj7.s1(v4bVar2.a).k4(paymentForm.users, false);
                                    v4bVar2.q3 = paymentForm;
                                    bm.r(d1bVar);
                                    bm.f3(d1bVar);
                                    return;
                                }
                                e41 Z = v4bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                v4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    oj7.s1(v4bVar2.a).k4(paymentForm2.users, false);
                                    v4bVar2.q3 = paymentForm2;
                                    v4bVar2.b2();
                                    return;
                                }
                                e41 Z2 = v4bVar2.j().Z(tL_error2);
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
                        v4b v4bVar2 = v4bVar;
                        switch (b2) {
                            case 0:
                                d1b d1bVar = v4bVar2.s3;
                                v4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    oj7.s1(v4bVar2.a).k4(paymentForm.users, false);
                                    v4bVar2.q3 = paymentForm;
                                    bm.r(d1bVar);
                                    bm.f3(d1bVar);
                                    return;
                                }
                                e41 Z = v4bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                v4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    oj7.s1(v4bVar2.a).k4(paymentForm2.users, false);
                                    v4bVar2.q3 = paymentForm2;
                                    v4bVar2.b2();
                                    return;
                                }
                                e41 Z2 = v4bVar2.j().Z(tL_error2);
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
