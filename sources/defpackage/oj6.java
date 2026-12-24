package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class oj6 implements RequestDelegate {
    public final byte a;
    public final bk6 b;

    public oj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        byte b = this.a;
        final bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                bk6Var.getClass();
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk6 bk6Var2 = bk6Var;
                        switch (b2) {
                            case 0:
                                bk6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    j41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    m0c.x(null, 2131743356, j41.b0(bk6Var2), null);
                                    return;
                                } else {
                                    bk6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    bk6Var2.b.b(false);
                                    j41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    bk6Var2.b.b(false);
                                    m0c.x(null, 2131743356, j41.b0(bk6Var2), null);
                                    return;
                                } else {
                                    bk6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
            default:
                bm.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r4;
                        TLObject tLObject2 = tLObject;
                        TLRPC.TL_error tL_error2 = tL_error;
                        bk6 bk6Var2 = bk6Var;
                        switch (b2) {
                            case 0:
                                bk6Var2.b.b(false);
                                if (tL_error2 != null) {
                                    j41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    m0c.x(null, 2131743356, j41.b0(bk6Var2), null);
                                    return;
                                } else {
                                    bk6Var2.finishFragment();
                                    return;
                                }
                            default:
                                if (tL_error2 != null) {
                                    bk6Var2.b.b(false);
                                    j41.e0(tL_error2);
                                    return;
                                } else if (tLObject2 instanceof TLRPC.TL_boolFalse) {
                                    bk6Var2.b.b(false);
                                    m0c.x(null, 2131743356, j41.b0(bk6Var2), null);
                                    return;
                                } else {
                                    bk6Var2.finishFragment();
                                    return;
                                }
                        }
                    }
                });
                return;
        }
    }
}
