package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class bi6 implements RequestDelegate {
    public final byte a;
    public final oi6 b;

    public bi6(oi6 oi6Var, byte b) {
        this.a = b;
        this.b = oi6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final oi6 oi6Var = this.b;
        switch (b) {
            case 0:
                oi6Var.getClass();
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oi6 oi6Var2 = oi6Var;
                        switch (b2) {
                            case 0:
                                oi6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    gwb.x(null, 2131743453, m41.b0(oi6Var2), null);
                                    return;
                                } else {
                                    oi6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    oi6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    oi6Var2.b.b(false);
                                    gwb.x(null, 2131743453, m41.b0(oi6Var2), null);
                                    return;
                                } else {
                                    oi6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                am.f3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        oi6 oi6Var2 = oi6Var;
                        switch (b2) {
                            case 0:
                                oi6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    gwb.x(null, 2131743453, m41.b0(oi6Var2), null);
                                    return;
                                } else {
                                    oi6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    oi6Var2.b.b(false);
                                    m41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    oi6Var2.b.b(false);
                                    gwb.x(null, 2131743453, m41.b0(oi6Var2), null);
                                    return;
                                } else {
                                    oi6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
