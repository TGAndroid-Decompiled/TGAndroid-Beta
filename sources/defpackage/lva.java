package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class lva implements RequestDelegate {
    public final byte a;
    public final kxa b;

    public lva(kxa kxaVar, byte b) {
        this.a = b;
        this.b = kxaVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final kxa kxaVar = this.b;
        switch (b) {
            case 0:
                kxaVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        kxa kxaVar2 = kxaVar;
                        switch (b2) {
                            case 0:
                                vta vtaVar = kxaVar2.s3;
                                kxaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ce7.s1(kxaVar2.a).j4(paymentForm.users, false);
                                    kxaVar2.q3 = paymentForm;
                                    gl.r(vtaVar);
                                    gl.d3(vtaVar);
                                    return;
                                }
                                w21 Z = kxaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                kxaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ce7.s1(kxaVar2.a).j4(paymentForm2.users, false);
                                    kxaVar2.q3 = paymentForm2;
                                    kxaVar2.f2();
                                    return;
                                }
                                w21 Z2 = kxaVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        kxa kxaVar2 = kxaVar;
                        switch (b2) {
                            case 0:
                                vta vtaVar = kxaVar2.s3;
                                kxaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ce7.s1(kxaVar2.a).j4(paymentForm.users, false);
                                    kxaVar2.q3 = paymentForm;
                                    gl.r(vtaVar);
                                    gl.d3(vtaVar);
                                    return;
                                }
                                w21 Z = kxaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                kxaVar2.p3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ce7.s1(kxaVar2.a).j4(paymentForm2.users, false);
                                    kxaVar2.q3 = paymentForm2;
                                    kxaVar2.f2();
                                    return;
                                }
                                w21 Z2 = kxaVar2.j().Z(tL_error2);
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
