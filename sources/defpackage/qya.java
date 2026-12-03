package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qya implements RequestDelegate {
    public final byte a;
    public final p0b b;

    public qya(p0b p0bVar, byte b) {
        this.a = b;
        this.b = p0bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final p0b p0bVar = this.b;
        switch (b) {
            case 0:
                p0bVar.getClass();
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        p0b p0bVar2 = p0bVar;
                        switch (b2) {
                            case 0:
                                axa axaVar = p0bVar2.o3;
                                p0bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    yg7.s1(p0bVar2.a).i4(paymentForm.users, false);
                                    p0bVar2.m3 = paymentForm;
                                    ol.r(axaVar);
                                    ol.d3(axaVar);
                                    return;
                                }
                                t31 Z = p0bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                p0bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    yg7.s1(p0bVar2.a).i4(paymentForm2.users, false);
                                    p0bVar2.m3 = paymentForm2;
                                    p0bVar2.Z1();
                                    return;
                                }
                                t31 Z2 = p0bVar2.j().Z(tL_error2);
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
                        p0b p0bVar2 = p0bVar;
                        switch (b2) {
                            case 0:
                                axa axaVar = p0bVar2.o3;
                                p0bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    yg7.s1(p0bVar2.a).i4(paymentForm.users, false);
                                    p0bVar2.m3 = paymentForm;
                                    ol.r(axaVar);
                                    ol.d3(axaVar);
                                    return;
                                }
                                t31 Z = p0bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                p0bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    yg7.s1(p0bVar2.a).i4(paymentForm2.users, false);
                                    p0bVar2.m3 = paymentForm2;
                                    p0bVar2.Z1();
                                    return;
                                }
                                t31 Z2 = p0bVar2.j().Z(tL_error2);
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
