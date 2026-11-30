package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class kd6 implements RequestDelegate {
    public final byte a;
    public final xd6 b;

    public kd6(xd6 xd6Var, byte b) {
        this.a = b;
        this.b = xd6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final xd6 xd6Var = this.b;
        switch (b) {
            case 0:
                xd6Var.getClass();
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xd6 xd6Var2 = xd6Var;
                        switch (b2) {
                            case 0:
                                xd6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    e31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    mqb.x(null, 2131743526, e31.b0(xd6Var2), null);
                                    return;
                                } else {
                                    xd6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    xd6Var2.b.b(false);
                                    e31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    xd6Var2.b.b(false);
                                    mqb.x(null, 2131743526, e31.b0(xd6Var2), null);
                                    return;
                                } else {
                                    xd6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                gl.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        xd6 xd6Var2 = xd6Var;
                        switch (b2) {
                            case 0:
                                xd6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    e31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    mqb.x(null, 2131743526, e31.b0(xd6Var2), null);
                                    return;
                                } else {
                                    xd6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    xd6Var2.b.b(false);
                                    e31.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    xd6Var2.b.b(false);
                                    mqb.x(null, 2131743526, e31.b0(xd6Var2), null);
                                    return;
                                } else {
                                    xd6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
