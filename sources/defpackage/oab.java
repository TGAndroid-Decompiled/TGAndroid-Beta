package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oab implements RequestDelegate {
    public final byte a;
    public final pcb b;

    public oab(pcb pcbVar, byte b) {
        this.a = b;
        this.b = pcbVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pcb pcbVar = this.b;
        switch (b) {
            case 0:
                pcbVar.getClass();
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        pcb pcbVar2 = pcbVar;
                        switch (b2) {
                            case 0:
                                u8b u8bVar = pcbVar2.w3;
                                pcbVar2.t3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ep7.s1(pcbVar2.a).k4(paymentForm.users, false);
                                    pcbVar2.u3 = paymentForm;
                                    cm.r(u8bVar);
                                    cm.f3(u8bVar);
                                    return;
                                }
                                w41 Z = pcbVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                pcbVar2.t3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ep7.s1(pcbVar2.a).k4(paymentForm2.users, false);
                                    pcbVar2.u3 = paymentForm2;
                                    pcbVar2.c2();
                                    return;
                                }
                                w41 Z2 = pcbVar2.j().Z(tL_error2);
                                Z2.u = true;
                                Z2.j();
                                return;
                        }
                    }
                });
                return;
            default:
                cm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        pcb pcbVar2 = pcbVar;
                        switch (b2) {
                            case 0:
                                u8b u8bVar = pcbVar2.w3;
                                pcbVar2.t3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    ep7.s1(pcbVar2.a).k4(paymentForm.users, false);
                                    pcbVar2.u3 = paymentForm;
                                    cm.r(u8bVar);
                                    cm.f3(u8bVar);
                                    return;
                                }
                                w41 Z = pcbVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                pcbVar2.t3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    ep7.s1(pcbVar2.a).k4(paymentForm2.users, false);
                                    pcbVar2.u3 = paymentForm2;
                                    pcbVar2.c2();
                                    return;
                                }
                                w41 Z2 = pcbVar2.j().Z(tL_error2);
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
