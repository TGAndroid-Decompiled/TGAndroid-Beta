package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kcb implements RequestDelegate {
    public final byte a;
    public final meb b;

    public kcb(meb mebVar, byte b) {
        this.a = b;
        this.b = mebVar;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final meb mebVar = this.b;
        switch (b) {
            case 0:
                mebVar.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLRPC.TL_error tL_error2 = tL_error;
                        TLObject tLObject2 = tLObject;
                        meb mebVar2 = mebVar;
                        switch (b2) {
                            case 0:
                                mebVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    pq7.v1(mebVar2.a).o4(paymentForm.users, false);
                                    mebVar2.w3 = paymentForm;
                                    mebVar2.e2();
                                    return;
                                }
                                w51 Z = mebVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                tab tabVar = mebVar2.y3;
                                mebVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    pq7.v1(mebVar2.a).o4(paymentForm2.users, false);
                                    mebVar2.w3 = paymentForm2;
                                    cn.r(tabVar);
                                    cn.g3(tabVar);
                                    return;
                                }
                                w51 Z2 = mebVar2.j().Z(tL_error2);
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
                        meb mebVar2 = mebVar;
                        switch (b2) {
                            case 0:
                                mebVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject2;
                                    pq7.v1(mebVar2.a).o4(paymentForm.users, false);
                                    mebVar2.w3 = paymentForm;
                                    mebVar2.e2();
                                    return;
                                }
                                w51 Z = mebVar2.j().Z(tL_error2);
                                Z.u = true;
                                Z.j();
                                return;
                            default:
                                tab tabVar = mebVar2.y3;
                                mebVar2.v3 = false;
                                if (tLObject2 instanceof TLRPC.PaymentForm) {
                                    TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject2;
                                    pq7.v1(mebVar2.a).o4(paymentForm2.users, false);
                                    mebVar2.w3 = paymentForm2;
                                    cn.r(tabVar);
                                    cn.g3(tabVar);
                                    return;
                                }
                                w51 Z2 = mebVar2.j().Z(tL_error2);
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
