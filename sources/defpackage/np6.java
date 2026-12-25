package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class np6 implements RequestDelegate {
    public final byte a;
    public final aq6 b;

    public np6(aq6 aq6Var, byte b) {
        this.a = b;
        this.b = aq6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final aq6 aq6Var = this.b;
        switch (b) {
            case 0:
                aq6Var.getClass();
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        aq6 aq6Var2 = aq6Var;
                        switch (b2) {
                            case 0:
                                aq6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    b61.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    bxb.v(null, 2131743328, b61.b0(aq6Var2), null);
                                    return;
                                } else {
                                    aq6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    aq6Var2.b.b(false);
                                    b61.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    aq6Var2.b.b(false);
                                    bxb.v(null, 2131743328, b61.b0(aq6Var2), null);
                                    return;
                                } else {
                                    aq6Var2.finishFragment();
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
                        aq6 aq6Var2 = aq6Var;
                        switch (b2) {
                            case 0:
                                aq6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    b61.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    bxb.v(null, 2131743328, b61.b0(aq6Var2), null);
                                    return;
                                } else {
                                    aq6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    aq6Var2.b.b(false);
                                    b61.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    aq6Var2.b.b(false);
                                    bxb.v(null, 2131743328, b61.b0(aq6Var2), null);
                                    return;
                                } else {
                                    aq6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
