package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class e0b implements RequestDelegate {
    public final byte a;
    public final d2b b;

    public e0b(d2b d2bVar, byte b) {
        this.a = b;
        this.b = d2bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.getClass();
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        d2b d2bVar2 = d2bVar;
                        switch (b2) {
                            case 0:
                                pya pyaVar = d2bVar2.o3;
                                d2bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    kh7.s1(d2bVar2.a).k4(paymentForm.users, false);
                                    d2bVar2.m3 = paymentForm;
                                    pl.r(pyaVar);
                                    pl.e3(pyaVar);
                                    return;
                                }
                                u31 Z = d2bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                d2bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    kh7.s1(d2bVar2.a).k4(paymentForm2.users, false);
                                    d2bVar2.m3 = paymentForm2;
                                    d2bVar2.Z1();
                                    return;
                                }
                                u31 Z2 = d2bVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                pl.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        d2b d2bVar2 = d2bVar;
                        switch (b2) {
                            case 0:
                                pya pyaVar = d2bVar2.o3;
                                d2bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    kh7.s1(d2bVar2.a).k4(paymentForm.users, false);
                                    d2bVar2.m3 = paymentForm;
                                    pl.r(pyaVar);
                                    pl.e3(pyaVar);
                                    return;
                                }
                                u31 Z = d2bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                d2bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    kh7.s1(d2bVar2.a).k4(paymentForm2.users, false);
                                    d2bVar2.m3 = paymentForm2;
                                    d2bVar2.Z1();
                                    return;
                                }
                                u31 Z2 = d2bVar2.j().Z(tL_error2);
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
