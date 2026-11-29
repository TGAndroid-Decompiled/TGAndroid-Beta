package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fe6 implements RequestDelegate {
    public final byte a;
    public final se6 b;

    public fe6(se6 se6Var, byte b) {
        this.a = b;
        this.b = se6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final se6 se6Var = this.b;
        switch (b) {
            case 0:
                se6Var.getClass();
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        se6 se6Var2 = se6Var;
                        switch (b2) {
                            case 0:
                                se6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    d41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    yqb.x(null, 2131743502, d41.b0(se6Var2), null);
                                    return;
                                } else {
                                    se6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    se6Var2.b.b(false);
                                    d41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    se6Var2.b.b(false);
                                    yqb.x(null, 2131743502, d41.b0(se6Var2), null);
                                    return;
                                } else {
                                    se6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        se6 se6Var2 = se6Var;
                        switch (b2) {
                            case 0:
                                se6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    d41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    yqb.x(null, 2131743502, d41.b0(se6Var2), null);
                                    return;
                                } else {
                                    se6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    se6Var2.b.b(false);
                                    d41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    se6Var2.b.b(false);
                                    yqb.x(null, 2131743502, d41.b0(se6Var2), null);
                                    return;
                                } else {
                                    se6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
