package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hg6 implements RequestDelegate {
    public final byte a;
    public final ug6 b;

    public hg6(ug6 ug6Var, byte b) {
        this.a = b;
        this.b = ug6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final ug6 ug6Var = this.b;
        switch (b) {
            case 0:
                ug6Var.getClass();
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        ug6 ug6Var2 = ug6Var;
                        switch (b2) {
                            case 0:
                                ug6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    b41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    utb.x(null, 2131743520, b41.b0(ug6Var2), null);
                                    return;
                                } else {
                                    ug6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    ug6Var2.b.b(false);
                                    b41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    ug6Var2.b.b(false);
                                    utb.x(null, 2131743520, b41.b0(ug6Var2), null);
                                    return;
                                } else {
                                    ug6Var2.finishFragment();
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
                        ug6 ug6Var2 = ug6Var;
                        switch (b2) {
                            case 0:
                                ug6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    b41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    utb.x(null, 2131743520, b41.b0(ug6Var2), null);
                                    return;
                                } else {
                                    ug6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    ug6Var2.b.b(false);
                                    b41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    ug6Var2.b.b(false);
                                    utb.x(null, 2131743520, b41.b0(ug6Var2), null);
                                    return;
                                } else {
                                    ug6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
