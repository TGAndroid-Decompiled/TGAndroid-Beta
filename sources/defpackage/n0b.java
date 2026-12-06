package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class n0b implements RequestDelegate {
    public final byte a;
    public final m2b b;

    public n0b(m2b m2bVar, byte b) {
        this.a = b;
        this.b = m2bVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final m2b m2bVar = this.b;
        switch (b) {
            case 0:
                m2bVar.getClass();
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        m2b m2bVar2 = m2bVar;
                        switch (b2) {
                            case 0:
                                yya yyaVar = m2bVar2.o3;
                                m2bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    qh7.s1(m2bVar2.a).k4(paymentForm.users, false);
                                    m2bVar2.m3 = paymentForm;
                                    ul.r(yyaVar);
                                    ul.e3(yyaVar);
                                    return;
                                }
                                z31 Z = m2bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                m2bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    qh7.s1(m2bVar2.a).k4(paymentForm2.users, false);
                                    m2bVar2.m3 = paymentForm2;
                                    m2bVar2.Z1();
                                    return;
                                }
                                z31 Z2 = m2bVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        m2b m2bVar2 = m2bVar;
                        switch (b2) {
                            case 0:
                                yya yyaVar = m2bVar2.o3;
                                m2bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    qh7.s1(m2bVar2.a).k4(paymentForm.users, false);
                                    m2bVar2.m3 = paymentForm;
                                    ul.r(yyaVar);
                                    ul.e3(yyaVar);
                                    return;
                                }
                                z31 Z = m2bVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                m2bVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    qh7.s1(m2bVar2.a).k4(paymentForm2.users, false);
                                    m2bVar2.m3 = paymentForm2;
                                    m2bVar2.Z1();
                                    return;
                                }
                                z31 Z2 = m2bVar2.j().Z(tL_error2);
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
