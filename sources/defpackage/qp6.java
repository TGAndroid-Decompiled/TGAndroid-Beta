package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qp6 implements RequestDelegate {
    public final byte a;
    public final dq6 b;

    public qp6(dq6 dq6Var, byte b) {
        this.a = b;
        this.b = dq6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final dq6 dq6Var = this.b;
        switch (b) {
            case 0:
                dq6Var.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dq6 dq6Var2 = dq6Var;
                        switch (b2) {
                            case 0:
                                dq6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    d61.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    xyb.v(null, 2131743325, d61.b0(dq6Var2), null);
                                    return;
                                } else {
                                    dq6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    dq6Var2.b.b(false);
                                    d61.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    dq6Var2.b.b(false);
                                    xyb.v(null, 2131743325, d61.b0(dq6Var2), null);
                                    return;
                                } else {
                                    dq6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        dq6 dq6Var2 = dq6Var;
                        switch (b2) {
                            case 0:
                                dq6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    d61.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    xyb.v(null, 2131743325, d61.b0(dq6Var2), null);
                                    return;
                                } else {
                                    dq6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    dq6Var2.b.b(false);
                                    d61.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    dq6Var2.b.b(false);
                                    xyb.v(null, 2131743325, d61.b0(dq6Var2), null);
                                    return;
                                } else {
                                    dq6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
