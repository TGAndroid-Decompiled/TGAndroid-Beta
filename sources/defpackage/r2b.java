package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class r2b implements RequestDelegate {
    public final byte a;
    public final t4b b;

    public r2b(t4b t4bVar, byte b) {
        this.a = b;
        this.b = t4bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final t4b t4bVar = this.b;
        switch (b) {
            case 0:
                t4bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        t4b t4bVar2 = t4bVar;
                        switch (b2) {
                            case 0:
                                b1b b1bVar = t4bVar2.s3;
                                t4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    mj7.s1(t4bVar2.a).k4(paymentForm.users, false);
                                    t4bVar2.q3 = paymentForm;
                                    bm.r(b1bVar);
                                    bm.f3(b1bVar);
                                    return;
                                }
                                e41 Z = t4bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                t4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    mj7.s1(t4bVar2.a).k4(paymentForm2.users, false);
                                    t4bVar2.q3 = paymentForm2;
                                    t4bVar2.b2();
                                    return;
                                }
                                e41 Z2 = t4bVar2.j().Z(tL_error2);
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
                        t4b t4bVar2 = t4bVar;
                        switch (b2) {
                            case 0:
                                b1b b1bVar = t4bVar2.s3;
                                t4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    mj7.s1(t4bVar2.a).k4(paymentForm.users, false);
                                    t4bVar2.q3 = paymentForm;
                                    bm.r(b1bVar);
                                    bm.f3(b1bVar);
                                    return;
                                }
                                e41 Z = t4bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                t4bVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    mj7.s1(t4bVar2.a).k4(paymentForm2.users, false);
                                    t4bVar2.q3 = paymentForm2;
                                    t4bVar2.b2();
                                    return;
                                }
                                e41 Z2 = t4bVar2.j().Z(tL_error2);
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
