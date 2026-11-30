package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pe6 implements RequestDelegate {
    public final byte a;
    public final cf6 b;

    public pe6(cf6 cf6Var, byte b) {
        this.a = b;
        this.b = cf6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final cf6 cf6Var = this.b;
        switch (b) {
            case 0:
                cf6Var.getClass();
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cf6 cf6Var2 = cf6Var;
                        switch (b2) {
                            case 0:
                                cf6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    e31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    irb.y(null, 2131743526, e31.b0(cf6Var2), null);
                                    return;
                                } else {
                                    cf6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    cf6Var2.b.b(false);
                                    e31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    cf6Var2.b.b(false);
                                    irb.y(null, 2131743526, e31.b0(cf6Var2), null);
                                    return;
                                } else {
                                    cf6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                hl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        cf6 cf6Var2 = cf6Var;
                        switch (b2) {
                            case 0:
                                cf6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    e31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    irb.y(null, 2131743526, e31.b0(cf6Var2), null);
                                    return;
                                } else {
                                    cf6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    cf6Var2.b.b(false);
                                    e31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    cf6Var2.b.b(false);
                                    irb.y(null, 2131743526, e31.b0(cf6Var2), null);
                                    return;
                                } else {
                                    cf6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
