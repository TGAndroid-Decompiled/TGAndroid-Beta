package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class o4b implements RequestDelegate {
    public final byte a;
    public final o6b b;

    public o4b(o6b o6bVar, byte b) {
        this.a = b;
        this.b = o6bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final o6b o6bVar = this.b;
        switch (b) {
            case 0:
                o6bVar.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        o6b o6bVar2 = o6bVar;
                        switch (b2) {
                            case 0:
                                o6bVar2.s3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    pk7.u1(o6bVar2.a).m4(paymentForm.users, false);
                                    o6bVar2.t3 = paymentForm;
                                    o6bVar2.e2();
                                    return;
                                }
                                b41 Z = o6bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                y2b y2bVar = o6bVar2.v3;
                                o6bVar2.s3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    pk7.u1(o6bVar2.a).m4(paymentForm2.users, false);
                                    o6bVar2.t3 = paymentForm2;
                                    bm.r(y2bVar);
                                    bm.g3(y2bVar);
                                    return;
                                }
                                b41 Z2 = o6bVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        o6b o6bVar2 = o6bVar;
                        switch (b2) {
                            case 0:
                                o6bVar2.s3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    pk7.u1(o6bVar2.a).m4(paymentForm.users, false);
                                    o6bVar2.t3 = paymentForm;
                                    o6bVar2.e2();
                                    return;
                                }
                                b41 Z = o6bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                y2b y2bVar = o6bVar2.v3;
                                o6bVar2.s3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    pk7.u1(o6bVar2.a).m4(paymentForm2.users, false);
                                    o6bVar2.t3 = paymentForm2;
                                    bm.r(y2bVar);
                                    bm.g3(y2bVar);
                                    return;
                                }
                                b41 Z2 = o6bVar2.j().Z(tL_error2);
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
