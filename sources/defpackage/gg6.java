package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gg6 implements RequestDelegate {
    public final byte a;
    public final tg6 b;

    public gg6(tg6 tg6Var, byte b) {
        this.a = b;
        this.b = tg6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final tg6 tg6Var = this.b;
        switch (b) {
            case 0:
                tg6Var.getClass();
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tg6 tg6Var2 = tg6Var;
                        switch (b2) {
                            case 0:
                                tg6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    b41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    ttb.x(null, 2131743520, b41.b0(tg6Var2), null);
                                    return;
                                } else {
                                    tg6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    tg6Var2.b.b(false);
                                    b41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    tg6Var2.b.b(false);
                                    ttb.x(null, 2131743520, b41.b0(tg6Var2), null);
                                    return;
                                } else {
                                    tg6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        tg6 tg6Var2 = tg6Var;
                        switch (b2) {
                            case 0:
                                tg6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    b41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    ttb.x(null, 2131743520, b41.b0(tg6Var2), null);
                                    return;
                                } else {
                                    tg6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    tg6Var2.b.b(false);
                                    b41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    tg6Var2.b.b(false);
                                    ttb.x(null, 2131743520, b41.b0(tg6Var2), null);
                                    return;
                                } else {
                                    tg6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
