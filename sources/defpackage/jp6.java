package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jp6 implements RequestDelegate {
    public final byte a;
    public final wp6 b;

    public jp6(wp6 wp6Var, byte b) {
        this.a = b;
        this.b = wp6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final wp6 wp6Var = this.b;
        switch (b) {
            case 0:
                wp6Var.getClass();
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wp6 wp6Var2 = wp6Var;
                        switch (b2) {
                            case 0:
                                wp6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    x51.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    ayb.v(null, 2131743328, x51.b0(wp6Var2), null);
                                    return;
                                } else {
                                    wp6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    wp6Var2.b.b(false);
                                    x51.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    wp6Var2.b.b(false);
                                    ayb.v(null, 2131743328, x51.b0(wp6Var2), null);
                                    return;
                                } else {
                                    wp6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                an.h3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        wp6 wp6Var2 = wp6Var;
                        switch (b2) {
                            case 0:
                                wp6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    x51.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    ayb.v(null, 2131743328, x51.b0(wp6Var2), null);
                                    return;
                                } else {
                                    wp6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    wp6Var2.b.b(false);
                                    x51.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    wp6Var2.b.b(false);
                                    ayb.v(null, 2131743328, x51.b0(wp6Var2), null);
                                    return;
                                } else {
                                    wp6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
