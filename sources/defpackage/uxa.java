package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uxa implements RequestDelegate {
    public final byte a;
    public final tza b;

    public uxa(tza tzaVar, byte b) {
        this.a = b;
        this.b = tzaVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tza tzaVar = this.b;
        switch (b) {
            case 0:
                tzaVar.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        tza tzaVar2 = tzaVar;
                        switch (b2) {
                            case 0:
                                ewa ewaVar = tzaVar2.o3;
                                tzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(tzaVar2.a).j4(paymentForm.users, false);
                                    tzaVar2.m3 = paymentForm;
                                    gl.r(ewaVar);
                                    gl.d3(ewaVar);
                                    return;
                                }
                                h31 Z = tzaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                tzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(tzaVar2.a).j4(paymentForm2.users, false);
                                    tzaVar2.m3 = paymentForm2;
                                    tzaVar2.Z1();
                                    return;
                                }
                                h31 Z2 = tzaVar2.j().Z(tL_error2);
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
                        tza tzaVar2 = tzaVar;
                        switch (b2) {
                            case 0:
                                ewa ewaVar = tzaVar2.o3;
                                tzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(tzaVar2.a).j4(paymentForm.users, false);
                                    tzaVar2.m3 = paymentForm;
                                    gl.r(ewaVar);
                                    gl.d3(ewaVar);
                                    return;
                                }
                                h31 Z = tzaVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                tzaVar2.l3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    fg7.s1(tzaVar2.a).j4(paymentForm2.users, false);
                                    tzaVar2.m3 = paymentForm2;
                                    tzaVar2.Z1();
                                    return;
                                }
                                h31 Z2 = tzaVar2.j().Z(tL_error2);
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
