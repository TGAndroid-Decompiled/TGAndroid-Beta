package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class mbb implements RequestDelegate {
    public final byte a;
    public final ndb b;

    public mbb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ndb ndbVar = this.b;
        switch (b) {
            case 0:
                ndbVar.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ndb ndbVar2 = ndbVar;
                        switch (b2) {
                            case 0:
                                ndbVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    cq7.w1(ndbVar2.a).p4(paymentForm.users, false);
                                    ndbVar2.w3 = paymentForm;
                                    ndbVar2.e2();
                                    return;
                                }
                                u51 Z = ndbVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                u9b u9bVar = ndbVar2.y3;
                                ndbVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    cq7.w1(ndbVar2.a).p4(paymentForm2.users, false);
                                    ndbVar2.w3 = paymentForm2;
                                    cn.r(u9bVar);
                                    cn.g3(u9bVar);
                                    return;
                                }
                                u51 Z2 = ndbVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        ndb ndbVar2 = ndbVar;
                        switch (b2) {
                            case 0:
                                ndbVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    cq7.w1(ndbVar2.a).p4(paymentForm.users, false);
                                    ndbVar2.w3 = paymentForm;
                                    ndbVar2.e2();
                                    return;
                                }
                                u51 Z = ndbVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                u9b u9bVar = ndbVar2.y3;
                                ndbVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    cq7.w1(ndbVar2.a).p4(paymentForm2.users, false);
                                    ndbVar2.w3 = paymentForm2;
                                    cn.r(u9bVar);
                                    cn.g3(u9bVar);
                                    return;
                                }
                                u51 Z2 = ndbVar2.j().Z(tL_error2);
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
