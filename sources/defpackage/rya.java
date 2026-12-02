package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class rya implements RequestDelegate {
    public final byte a;
    public final q0b b;

    public rya(q0b q0bVar, byte b) {
        this.a = b;
        this.b = q0bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final q0b q0bVar = this.b;
        switch (b) {
            case 0:
                q0bVar.getClass();
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        q0b q0bVar2 = q0bVar;
                        switch (b2) {
                            case 0:
                                bxa bxaVar = q0bVar2.o3;
                                q0bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    zg7.s1(q0bVar2.a).i4(paymentForm.users, false);
                                    q0bVar2.m3 = paymentForm;
                                    ol.r(bxaVar);
                                    ol.d3(bxaVar);
                                    return;
                                }
                                t31 Z = q0bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                q0bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    zg7.s1(q0bVar2.a).i4(paymentForm2.users, false);
                                    q0bVar2.m3 = paymentForm2;
                                    q0bVar2.Z1();
                                    return;
                                }
                                t31 Z2 = q0bVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        q0b q0bVar2 = q0bVar;
                        switch (b2) {
                            case 0:
                                bxa bxaVar = q0bVar2.o3;
                                q0bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    zg7.s1(q0bVar2.a).i4(paymentForm.users, false);
                                    q0bVar2.m3 = paymentForm;
                                    ol.r(bxaVar);
                                    ol.d3(bxaVar);
                                    return;
                                }
                                t31 Z = q0bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                q0bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    zg7.s1(q0bVar2.a).i4(paymentForm2.users, false);
                                    q0bVar2.m3 = paymentForm2;
                                    q0bVar2.Z1();
                                    return;
                                }
                                t31 Z2 = q0bVar2.j().Z(tL_error2);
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
