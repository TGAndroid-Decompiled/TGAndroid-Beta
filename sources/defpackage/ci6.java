package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ci6 implements RequestDelegate {
    public final byte a;
    public final pi6 b;

    public ci6(pi6 pi6Var, byte b) {
        this.a = b;
        this.b = pi6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pi6 pi6Var = this.b;
        switch (b) {
            case 0:
                pi6Var.getClass();
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pi6 pi6Var2 = pi6Var;
                        switch (b2) {
                            case 0:
                                pi6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    kwb.x(null, 2131743467, m41.b0(pi6Var2), null);
                                    return;
                                } else {
                                    pi6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    pi6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    pi6Var2.b.b(false);
                                    kwb.x(null, 2131743467, m41.b0(pi6Var2), null);
                                    return;
                                } else {
                                    pi6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                bm.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        pi6 pi6Var2 = pi6Var;
                        switch (b2) {
                            case 0:
                                pi6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    kwb.x(null, 2131743467, m41.b0(pi6Var2), null);
                                    return;
                                } else {
                                    pi6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    pi6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    pi6Var2.b.b(false);
                                    kwb.x(null, 2131743467, m41.b0(pi6Var2), null);
                                    return;
                                } else {
                                    pi6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
