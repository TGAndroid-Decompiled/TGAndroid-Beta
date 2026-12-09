package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class i1b implements RequestDelegate {
    public final byte a;
    public final h3b b;

    public i1b(h3b h3bVar, byte b) {
        this.a = b;
        this.b = h3bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final h3b h3bVar = this.b;
        switch (b) {
            case 0:
                h3bVar.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        h3b h3bVar2 = h3bVar;
                        switch (b2) {
                            case 0:
                                h3bVar2.m3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    xi7.s1(h3bVar2.a).k4(paymentForm.users, false);
                                    h3bVar2.n3 = paymentForm;
                                    h3bVar2.Z1();
                                    return;
                                }
                                e41 Z = h3bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                tza tzaVar = h3bVar2.p3;
                                h3bVar2.m3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    xi7.s1(h3bVar2.a).k4(paymentForm2.users, false);
                                    h3bVar2.n3 = paymentForm2;
                                    bm.r(tzaVar);
                                    bm.f3(tzaVar);
                                    return;
                                }
                                e41 Z2 = h3bVar2.j().Z(tL_error2);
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
                        h3b h3bVar2 = h3bVar;
                        switch (b2) {
                            case 0:
                                h3bVar2.m3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    xi7.s1(h3bVar2.a).k4(paymentForm.users, false);
                                    h3bVar2.n3 = paymentForm;
                                    h3bVar2.Z1();
                                    return;
                                }
                                e41 Z = h3bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                tza tzaVar = h3bVar2.p3;
                                h3bVar2.m3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    xi7.s1(h3bVar2.a).k4(paymentForm2.users, false);
                                    h3bVar2.n3 = paymentForm2;
                                    bm.r(tzaVar);
                                    bm.f3(tzaVar);
                                    return;
                                }
                                e41 Z2 = h3bVar2.j().Z(tL_error2);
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
